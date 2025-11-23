package com.mlsolucoes.process.pdf;

import java.lang.Thread.UncaughtExceptionHandler;
import java.util.ArrayList;
import java.util.List;

public class ThreadControllerError implements UncaughtExceptionHandler {

	private List<Throwable> erros;

	public ThreadControllerError() {
		this.erros = new ArrayList<>();
	}

	@Override
	public void uncaughtException(Thread t, Throwable e) {
		synchronized (erros) {
			erros.add(e);
		}
	}

	public List<Throwable> getErros() {
		return erros;
	}

}
