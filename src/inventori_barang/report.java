package inventori_barang;
/**
*
* @Author Kelompok 2
    Hiyatul Wizdan - 202143500107
    Indah Rizki Amelia - 202143500179
    Ferryansyah Putra - 202243570059
    Ade Kurniawan - 202443579020
    Arief Rahman Hakim - 202443570048
*/


import net.sf.jasperreports.view.*;
import net.sf.jasperreports.engine.design.*;
import net.sf.jasperreports.engine.*;

import java.io.File;
import javax.swing.JOptionPane;

import java.sql.*;
import java.util.HashMap;
import java.util.Map;
import net.sf.jasperreports.engine.util.JRLoader;
public class report {
    public report(){}

    //konstruktor dua parameter
    public report(String filename, Connection conn){
        try {
            File report = new File(filename);
            JasperReport jreprt = (JasperReport)JRLoader.loadObject(report);
            JasperPrint jprintt = JasperFillManager.fillReport(jreprt,null, conn);
            JasperViewer.viewReport(jprintt,false);
        } catch (JRException e) {
            JOptionPane.showMessageDialog(null, "Gagal Membuka Laporan","Cetak Laporan",JOptionPane.ERROR_MESSAGE);
        }
    }
}
