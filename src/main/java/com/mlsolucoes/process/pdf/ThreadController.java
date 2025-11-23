package com.mlsolucoes.process.pdf;

import java.util.ArrayList;
import java.util.List;


public class ThreadController {
	private List<Thread> threads;
	private ThreadControllerError error;

	public ThreadController() {
		this.threads = new ArrayList<Thread>();
		this.error = new ThreadControllerError();
	}

	public void adicionar(Thread t) {
		t.setUncaughtExceptionHandler(error);
		threads.add(t);
	}

	public void iniciar() throws Exception {
		if (threads.size() == 0) {
			return;
		}

		for (Thread t : threads) {
			t.start();
		}

		for (Thread t : threads) {
			t.join();
		}

		threads.clear();
	}

	public void iniciar(int max) throws Exception {
		if (threads.size() == 0) {
			return;
		}

		int count;
		while (threads.size() > 0) {
			count = 0;
			for (int i = 0; i < max && i < threads.size(); i++) {
				threads.get(i).start();
				count++;
			}

			for (int i = 0; i < count; i++) {
				threads.get(i).join();
			}

			for (int i = 0; i < count; i++) {
				threads.remove(i--);
				count--;
			}
		}
	}

	public ThreadControllerError getError() {
		return error;
	}
}
