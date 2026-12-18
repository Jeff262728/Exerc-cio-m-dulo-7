void main() {

    Scanner scanner = new Scanner(System.in);

    IO.println("Digite o primeiro número:");
    int numero1 = scanner.nextInt();

    IO.println("Digite o segundo número:");
    int numero2 = scanner.nextInt();

    if (numero1 > numero2) {
        IO.println("O maior número é: " + numero1 + ".");
    } else if (numero2 > numero1) {
        IO.println("O maior número é: " + numero2 + ".");
    } else {
        IO.println("Os números são iguais!");
    }

    scanner.close();
}
