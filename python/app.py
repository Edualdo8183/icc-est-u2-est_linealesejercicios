
def run_sign_validator():
    signValidator = SignValidator()

    cadena1 = "{[()]}"   # VALIDO
    cadena2 = "{[(])}"   # NO VALIDO

    print("Cadena:", cadena1, "¿es válida?", signValidator.is_valid(cadena1))
    print("Cadena:", cadena2, "¿es válida?", signValidator.is_valid(cadena2))


if __name__ == "_main_":
    run_sign_validator()