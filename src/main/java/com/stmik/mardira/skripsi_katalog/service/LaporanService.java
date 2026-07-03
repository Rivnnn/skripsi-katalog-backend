package com.stmik.mardira.skripsi_katalog.service;

import java.io.ByteArrayOutputStream;
import java.util.List;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.stmik.mardira.skripsi_katalog.dto.response.SkripsiResponse;
import com.stmik.mardira.skripsi_katalog.model.Skripsi;
import com.stmik.mardira.skripsi_katalog.repository.SkripsiRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class LaporanService {

    private final SkripsiRepository skripsiRepository;

    public List<SkripsiResponse> getPreview(int tahun, int bulanDari, int bulanSampai) {
        List<SkripsiResponse> data = skripsiRepository.findForLaporan(tahun, bulanDari, bulanSampai)
                .stream()
                .map(this::toResponse)
                .toList();
        if (data.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Tidak ada data pada periode tersebut");
        }
        return data;
    }

    public byte[] exportExcel(int tahun, int bulanDari, int bulanSampai) {
        List<Skripsi> data = skripsiRepository.findForLaporan(tahun, bulanDari, bulanSampai);
        if (data.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Tidak ada data pada periode tersebut");
        }

        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Laporan Inventaris");

            Row header = sheet.createRow(0);
            String[] cols = {"No", "Judul", "Penulis", "Tahun",
                "Status Kurasi", "Status Fisik", "Lokasi Rak"};
            CellStyle headerStyle = workbook.createCellStyle();
            Font font = workbook.createFont();
            font.setBold(true);
            headerStyle.setFont(font);

            for (int i = 0; i < cols.length; i++) {
                Cell cell = header.createCell(i);
                cell.setCellValue(cols[i]);
                cell.setCellStyle(headerStyle);
                sheet.autoSizeColumn(i);
            }

            for (int i = 0; i < data.size(); i++) {
                Skripsi s = data.get(i);
                Row row = sheet.createRow(i + 1);
                row.createCell(0).setCellValue(i + 1);
                row.createCell(1).setCellValue(s.getJudul());
                row.createCell(2).setCellValue(s.getPenulis());
                row.createCell(3).setCellValue(s.getTahun());
                row.createCell(4).setCellValue(s.getStatusKurasi().name());
                row.createCell(5).setCellValue(s.getStatusFisik().name());
                row.createCell(6).setCellValue(
                        s.getRak() != null
                        ? s.getRak().getNamaRak() + " - " + s.getRak().getBaris()
                        : "-"
                );
            }

            ByteArrayOutputStream out = new ByteArrayOutputStream();
            workbook.write(out);
            return out.toByteArray();

        } catch (Exception e) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR, "Gagal generate laporan");
        }
    }

    private SkripsiResponse toResponse(Skripsi s) {
        return SkripsiResponse.builder()
                .id(s.getId())
                .judul(s.getJudul())
                .penulis(s.getPenulis())
                .tahun(s.getTahun())
                .abstrak(s.getAbstrak())
                .statusKurasi(s.getStatusKurasi())
                .statusFisik(s.getStatusFisik())
                .rakId(s.getRak().getId())
                .namaRak(s.getRak().getNamaRak())
                .baris(s.getRak().getBaris())
                .dikurasiOleh(s.getDikurasiOleh() != null ? s.getDikurasiOleh().getNamaLengkap() : null)
                .dikurasiAt(s.getDikurasiAt())
                .createdAt(s.getCreatedAt())
                .updatedAt(s.getUpdatedAt())
                .build();
    }
}
