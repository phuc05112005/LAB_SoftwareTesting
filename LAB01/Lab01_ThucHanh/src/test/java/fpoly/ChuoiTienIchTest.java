/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fpoly;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

public class ChuoiTienIchTest {

    ChuoiTienIch c = new ChuoiTienIch();

    @Test
    public void testDaoNguoc() {
        assertEquals("cba", c.daoNguoc("abc"));
    }

    @ParameterizedTest(name = "{0} la chuoi doi xung")
    @ValueSource(strings = {"aba", "Level", "radar", "x"})
    public void testLaDoiXung(String s) {
        assertTrue(c.laDoiXung(s));
    }

    @ParameterizedTest(name = "{0} co {1} nguyen am")
    @CsvSource({"java, 2", "fpoly, 2", "xyz, 1", "bcd, 0"})
    public void testDemNguyenAm(String s, int mongDoi) {
        assertEquals(mongDoi, c.demNguyenAm(s));
    }
}