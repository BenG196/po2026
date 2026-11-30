package agh.po.symulator;

import static org.junit.Assert.*;
import org.junit.Assert;
import org.junit.Test;

public class SilnikTest {
    Silnik silnikTestowy = new Silnik("Testowy1", "Testowy2", 8000);


    @Test
    public void testSilnik(){

        silnikTestowy.uruchom();
        Assert.assertEquals(1000, silnikTestowy.getObroty());

        silnikTestowy.zwiększObroty(1000);
        Assert.assertEquals(2000, silnikTestowy.getObroty());

        silnikTestowy.zatrzymaj();
        Assert.assertEquals(0, silnikTestowy.getObroty());
    }
}