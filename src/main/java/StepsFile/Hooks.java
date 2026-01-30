package StepsFile;

import ExcelRead.BaseMethod;
import io.cucumber.java.After;

public class Hooks {

    BaseMethod bm;

    public Hooks() {
        bm = new BaseMethod();
    }

    @After
    public void teardown() {
        bm.quitDriver();
    }
}