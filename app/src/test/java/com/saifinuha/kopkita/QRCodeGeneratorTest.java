package com.saifinuha.kopkita;

import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import org.junit.Test;
import static org.junit.Assert.assertNotNull;

public class QRCodeGeneratorTest {

    @Test
    public void testGenerateBitMatrix_Success() throws WriterException {
        String content = "KopiKita Order #1001";
        BitMatrix matrix = QRCodeGenerator.generateBitMatrix(content, 200, 200);

        assertNotNull(matrix);
        org.junit.Assert.assertEquals(200, matrix.getWidth());
        org.junit.Assert.assertEquals(200, matrix.getHeight());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGenerateBitMatrix_EmptyContent_ThrowsException() throws WriterException {
        QRCodeGenerator.generateBitMatrix("", 200, 200);
    }
}
