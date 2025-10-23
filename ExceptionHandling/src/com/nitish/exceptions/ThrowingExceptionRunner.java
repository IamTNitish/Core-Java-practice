package com.nitish.exceptions;

public class ThrowingExceptionRunner {

	static class Amount {

		private String currency;
		private int amount;

		public Amount(String currency, int amount) {
			super();
			this.currency = currency;
			this.amount = amount;
		}

		@Override
		public String toString() {
			return currency + " " + amount;
		}

		public void add(Amount that) throws CurrenciesNotMatchException {
			if (!this.currency.equals(that.currency)) {
				throw new CurrenciesNotMatchException("Currencies do not match");
			}
			this.amount = this.amount + that.amount;
			// this.currency = this.currency + that.currency;

		}
	}

	public static void main(String[] args) throws CurrenciesNotMatchException {

		Amount amount1 = new Amount("US", 100);
		Amount amount2 = new Amount("EUR", 200);
		amount1.add(amount2);
		System.out.println(amount1);

	}

	static class CurrenciesNotMatchException extends Exception {

		public CurrenciesNotMatchException(String message) {

			super(message);

			System.out.println(message + "Hello");

		}

	}

}
