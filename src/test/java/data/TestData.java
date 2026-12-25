package data;

import org.codehaus.groovy.ast.expr.GStringExpression;

import static data.TestDataGenerator.*;

public class TestData {

    public static final String userName = getUserName();

    public static final String password = getPassword();

    public static final String firstName = getFirstName();

    public static final String lastName = getLastName();

    public static final String email = getEmail();

    public static final String author = getAuthor();

    public static final Integer publicationYear = getYear();

    public static final String description = "Some description";

    public static final String telegramUrl = "https://t.me/qa_guru";

    public static final String registrationIPRegexp = "^((25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)\\.){3}"
            + "(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)$";

    public static final String alreadyExistsUserText = "A user with that username already exists.";

    public static final String  requiredFieldNorBeNullText = "This field may not be null.";

    public static final String invalidEmailText = "Enter a valid email address.";

    public static String wrongUsernameOrPasswordText = "Invalid username or password.";

    public static String invalidContentTypeErrorText = "JSON parse error - unexpected character: line 1 column 1 (char 0)";

    public static String invalidTokenText = "Token is invalid";

    public static String invalidTokenCode = "token_not_valid";

    public static String userNotFoundText = "User not found";

    public static String userNotFoundCode = "user_not_found";

    public static String authenticationErrorText = "Authentication credentials were not provided.";

    public static String noBookReviewMatchesText = "No BookReview matches the given query.";

    public static String permissionDeniedText = "You do not have permission to perform this action.";
}
