package pl.mgodyn.asciiart.application.validator;

import pl.mgodyn.asciiart.application.validator.rules.FileExistenceValidationRule;
import pl.mgodyn.asciiart.application.validator.rules.FileExtensionValidationRule;
import pl.mgodyn.asciiart.application.validator.rules.LengthValidationRule;
import pl.mgodyn.asciiart.utils.ImageUtils;

public final class AsciiArtValidationChain {

    private AsciiArtValidationChain() {
    }

    public static boolean validateAndHandleErrors(String[] args) {
        if (!validate(new LengthValidationRule(), args)) {
            return false;
        }
        if (ImageUtils.isWebUrl(args[0])) {
            return true;
        }
        return validate(new FileExistenceValidationRule(), args) &&
                validate(new FileExtensionValidationRule(), args);
    }

    private static boolean validate(ValidationRule rule, String[] args) {
        if (!rule.isValid(args)) {
            System.err.println(rule.getErrorMessage());
            return false;
        }
        return true;
    }
}
