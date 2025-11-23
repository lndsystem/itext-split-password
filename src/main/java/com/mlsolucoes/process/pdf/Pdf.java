package com.mlsolucoes.process.pdf;

import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import com.google.common.collect.Lists;
import com.itextpdf.text.Document;
import com.itextpdf.text.pdf.PdfCopy;
import com.itextpdf.text.pdf.PdfImportedPage;
import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.PdfWriter;

public class Pdf {

	public static void splitPdfByIndice(String pdf, final String diretorioSaida, List<PdfIndice> indices, Integer qtdThreads, boolean limpar) throws Exception {

		List<List<PdfIndice>> partLinhas = new ArrayList<>();

		if (indices.size() < qtdThreads)
			partLinhas.add(indices);
		else
			partLinhas = Lists.partition(indices, indices.size() / qtdThreads);

		ThreadController threads = new ThreadController();

		for (final List<PdfIndice> part : partLinhas) {
			threads.adicionar(new Thread(() -> {
				try {
					splitPdf(pdf, diretorioSaida, part);
				} catch (Exception e) {
					throw new RuntimeException(e);
				}
			}));
		}

		threads.iniciar();

		if (threads.getError().getErros() != null && threads.getError().getErros().isEmpty() == false)
			throw new Exception(threads.getError().getErros().get(0));

		if (limpar)
			new File(pdf).delete();
	}

	private static void splitPdf(String filePdf, String diretorioSaida, List<PdfIndice> indices) throws Exception {
		PdfReader pdfReader = new PdfReader(filePdf);
		new File(diretorioSaida).mkdirs();

		for (PdfIndice linha : indices) {

			File pdf = new File(diretorioSaida, linha.getNome() + ".pdf");
			FileOutputStream fos = new FileOutputStream(pdf);

			Document document = new Document();
			PdfCopy copy = new PdfCopy(document, fos);

			if (StringUtils.isNotBlank(linha.getSenha())) {
				copy.setEncryption( //
				        linha.getSenha().getBytes(), // Senha do usuário (para abrir)
				        linha.getSenha().getBytes(), // Senha do proprietário (para editar)
				        PdfWriter.ALLOW_PRINTING, // Permitir impressão
				        PdfWriter.ENCRYPTION_AES_128 // Criptografia AES 128-bit
				);
			}

			document.open();
			for (int i = linha.getInicio(); i <= linha.getFim(); i++) {
				PdfImportedPage page = copy.getImportedPage(pdfReader, i);
				copy.addPage(page);
			}
			document.close();
			fos.close();
		}

		pdfReader.close();
	}
}
