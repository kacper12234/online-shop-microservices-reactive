package com.micro.inventoryservice.util

import com.google.zxing.BarcodeFormat
import com.google.zxing.WriterException
import com.google.zxing.client.j2se.MatrixToImageConfig
import com.google.zxing.client.j2se.MatrixToImageWriter
import com.google.zxing.common.BitMatrix
import com.google.zxing.oned.EAN13Writer
import org.slf4j.LoggerFactory
import org.springframework.http.MediaType
import reactor.core.publisher.Mono
import reactor.core.publisher.MonoSink
import java.io.ByteArrayOutputStream
import java.io.IOException

object ZxingBarcodeGenerator {

    private val log = LoggerFactory.getLogger(this::class.java)

    fun generateBarCode(barcodeText: String): Mono<ByteArray> {
        return Mono.create<ByteArray> { sink: MonoSink<ByteArray?> ->
            try {
                val byteArrayOutputStream = ByteArrayOutputStream()
                val bitMatrix: BitMatrix = EAN13Writer().encode(barcodeText, BarcodeFormat.EAN_13, 300, 150)
                MatrixToImageWriter.writeToStream(
                    bitMatrix,
                    MediaType.IMAGE_PNG.subtype,
                    byteArrayOutputStream,
                    MatrixToImageConfig()
                )
                sink.success(byteArrayOutputStream.toByteArray())
            } catch (ex: IOException) {
                log.error("exception: ", ex)
                sink.error(ex)
            } catch (ex: WriterException) {
                log.error("exception: ", ex)
                sink.error(ex)
            }
        }
    }
}