/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fpoly;

public class ChuoiTienIch {

    public String daoNguoc(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    public boolean laDoiXung(String s) {
        String thuong = s.toLowerCase();
        return thuong.equals(daoNguoc(thuong));
    }

    public int demNguyenAm(String s) {
        int dem = 0;
        for (char c : s.toLowerCase().toCharArray()) {
            if ("aeiouy".indexOf(c) >= 0) {
                dem++;
            }
        }
        return dem;
    }
}
