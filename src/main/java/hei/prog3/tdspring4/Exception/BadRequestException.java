package hei.prog3.tdspring4.Exception;

public class BadRequestException extends RuntimeException{


        private String fieldName;
        private String errorMessage;

        public BadRequestException(String fieldName, String errorMessage) {
            super("Champ invalide: " + fieldName + " - " + errorMessage);
            this.fieldName = fieldName;
            this.errorMessage = errorMessage;
        }

        public BadRequestException(String message) {
            super(message);
            this.errorMessage = message;
        }

        public String getFieldName() {
            return fieldName;
        }

        public String getErrorMessage() {
            return errorMessage;
        }

}
