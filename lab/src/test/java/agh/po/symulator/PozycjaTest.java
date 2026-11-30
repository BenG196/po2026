package agh.po.symulator;

import static org.junit.Assert.*;
import org.junit.Assert;
import org.junit.Test;

public class PozycjaTest {

    @Test
    public void testKrokowDoCelu() {
        Pozycja p = new Pozycja(0.0, 0.0);
        Pozycja cel = new Pozycja(10.0, 0.0);


        p.przemieść(0.1, 20.0, cel);
        Assert.assertEquals(2.0, p.getX(), 0.001);


        p.przemieść(0.1, 20.0, cel);
        Assert.assertEquals(4.0, p.getX(), 0.001);


        p.przemieść(0.1, -10.0, cel);
        Assert.assertEquals(3.0, p.getX(), 0.001);

        p.przemieść(0.1, 5000000.0, cel);
        Assert.assertEquals(10.0, p.getX(), 0.001);
    }
}