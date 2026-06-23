package com.bbn.openmap.geo;

import com.bbn.openmap.dataAccess.iso8211.DDFField;
import com.bbn.openmap.dataAccess.iso8211.DDFFieldDefinition;
import com.bbn.openmap.dataAccess.iso8211.DDFModule;
import com.bbn.openmap.dataAccess.iso8211.DDFRecord;
import org.junit.Assert;
import org.junit.Test;

import java.io.File;
import java.io.IOException;

public class Iso8211Test {
    private static final String TEST_DATA = "10100AA_X0000.000";

    @Test
    public void testOpen8211() throws IOException {
        DDFModule module = new DDFModule();
        File testData = findTestData();

        Assert.assertTrue("Missing ISO 8211 test data: " + testData.getAbsolutePath(), testData.isFile());
        Assert.assertNotNull(module.open(testData.toURI().toString()));

        DDFRecord record = module.readRecord();
        Assert.assertNotNull("Expected at least one ISO 8211 data record", record);

        while (record != null) {
            System.out.print(record.toString());

            int fieldCnt = record.getFieldCount();
            for (int i = 0; i < fieldCnt; i++) {
                DDFField field = record.getField(i);
                DDFFieldDefinition fieldDefn = field.getFieldDefn();
                System.out.println(fieldDefn.getName());
            }

            record = module.readRecord();
            break;
        }

        module.close();
    }

    private File findTestData() {
        File current = new File(System.getProperty("user.dir"));

        while (current != null) {
            File testData = new File(current, TEST_DATA);
            if (testData.isFile()) {
                return testData;
            }
            current = current.getParentFile();
        }

        return new File(TEST_DATA);
    }
}
