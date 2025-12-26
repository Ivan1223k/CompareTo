import org.example.Main;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class TestFindMax {
    @Test
    public void intTest(){
        Integer[][] intMatrix = {{1,2,3},
                                {11,23,2},
                                {6,53,4}};
        Integer maxInt = Main.findMax(intMatrix);
        assertEquals (53,maxInt,0);
    }

    @Test
    public void charTest(){
        Character[][] charMatrix = {{'s','a'},
                                    {'e','d'},
                                    {'n','j'}};
        Character maxChar = Main.findMax(charMatrix);
        assertEquals ('s',maxChar,0);
    }
    @Test
    public void stringTest(){
        String[][] strMatrix = {{"Слово","Песня"},{"Обед","Экзамен"},{"Вот","Утро"}};
        String maxStr = Main.findMax(strMatrix);
        assertEquals("","Экзамен",maxStr);
    }
}
