package br.com.etematica.pet.service;

import br.com.etematica.pet.model.ProductModel;
import br.com.etematica.pet.repository.ProductRepository;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.FileInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.DecimalFormat;

@Service
public class UtilService {
    @Autowired
    ProductRepository productRepository;

    public String importProducts() {
        String filePath = "C:/Users/NICOL/OneDrive/Documentos/Pet/soh_produtos.xlsm"; //petshop13AB.xlsm"; // Replace with your file path
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) { // For .xls, use HSSFWorkbook

            // Access the worksheet by index (0-based)
            //Sheet sheet = workbook.getSheetAt(0);
            // Or by name:
            Sheet sheet = workbook.getSheet("produtos");

            // Iterate through rows and cells to read data
            for (Row row : sheet) {
                if (row.getRowNum() != 0) {
                    String codigo = "";
                    String gtin = "";
                    String descricao = "";
                    Integer ncm = 0;
                    BigDecimal preco = BigDecimal.valueOf(0l);
                    BigDecimal precoEllos = BigDecimal.valueOf(0l);

                    if (row.getCell(0) != null) {
                        if (row.getCell(0).getCellType() == CellType.NUMERIC) {
                            codigo = String.valueOf(row.getCell(0).getNumericCellValue());
                        }else{
                            codigo = row.getCell(0).getStringCellValue();
                        }
                    }
                    if (row.getCell(1).getCellType() == CellType.STRING) {
                        gtin = row.getCell(1).getStringCellValue();
                    } else if (row.getCell(1).getCellType() == CellType.NUMERIC) {
                        DecimalFormat defaultFormat = new DecimalFormat("0");
                        gtin = defaultFormat.format(row.getCell(1).getNumericCellValue());
                    } else {
                        System.out.println("GTIN " + row.getRowNum() + " " + row.getCell(1).getCellType());
                    }
                    descricao = row.getCell(2).getStringCellValue();
                    if (row.getCell(3) != null) {
                        ncm = (int) row.getCell(3).getNumericCellValue();
                    }
                    if (row.getCell(9) != null) {
                        preco = BigDecimal.valueOf(row.getCell(9).getNumericCellValue());
                    }
                    precoEllos = BigDecimal.valueOf(row.getCell(12).getNumericCellValue());

                    ProductModel productModel = ProductModel.builder()
                            .code(codigo)
                            .gtin(gtin)
                            .description(descricao)
                            .ncm(ncm)
                            .buyPrice(preco)
                            .sellPrice(precoEllos)
                            .build();
                    productRepository.save(productModel);
/*                for (Cell cell : row) {
                    // Process cell data based on its type
                    switch (cell.getCellType()) {
                        case STRING:
                            System.out.print(cell.getStringCellValue() + "\t");
                            break;
                        case NUMERIC:
                            System.out.print(cell.getNumericCellValue() + "\t");
                            break;
                        case BOOLEAN:
                            System.out.print(cell.getBooleanCellValue() + "\t");
                            break;
                        case FORMULA:
                            System.out.print(cell.getCellFormula() + "\t");
                            break;
                        default:
                            System.out.print("\t");
                    }
                    System.out.println(); // New line for each row
                }*/
                }
            }
        } catch (
                IOException e) {
            e.printStackTrace();
        }
        return "ok";
    }

}
