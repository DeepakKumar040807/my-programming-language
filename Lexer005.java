
import java.util.*;

public class Lexer005 {

    public static final Map<String, String> KEYWORDS = new HashMap<>();
    public static final Map<String, String> OPERATORS = new HashMap<>();
    public static final Map<String, String> PUNCTUATION = new HashMap<>();
    public static Map<Integer, HashMap<ArrayList<String>, ArrayList<String>>> Program = new HashMap<>();
    public static Queue<String> TempStorageToken = new LinkedList<>();
    public static Queue<String> TempStorageUserToken = new LinkedList<>();
    static int lineCounter;
    static {
        lineCounter = 0;
        // Keywords
        KEYWORDS.put("int", "TYPE");
        KEYWORDS.put("float", "TYPE");
        KEYWORDS.put("string", "TYPE");
        KEYWORDS.put("boolean", "TYPE");
        KEYWORDS.put("if", "IF");
        KEYWORDS.put("else", "ELSE");
        KEYWORDS.put("for", "FOR");
        KEYWORDS.put("while", "WHILE");
        KEYWORDS.put("return", "RETURN");
        KEYWORDS.put("func", "FUNC");
        KEYWORDS.put("class", "CLASS");
        KEYWORDS.put("true", "BOOLEAN_LITERAL");
        KEYWORDS.put("false", "BOOLEAN_LITERAL");

        // Operators
        OPERATORS.put("=", "ASSIGN");
        OPERATORS.put("+", "PLUS");
        OPERATORS.put("-", "MINUS");
        OPERATORS.put("*", "MULTIPLY");
        OPERATORS.put("/", "DIVIDE");
        OPERATORS.put("%", "MOD");
        OPERATORS.put("==", "EQUALS");
        OPERATORS.put("!=", "NOT_EQUALS");
        OPERATORS.put(">", "GREATER");
        OPERATORS.put("<", "LESS");
        OPERATORS.put(">=", "GREATER_EQUAL");
        OPERATORS.put("<=", "LESS_EQUAL");
        OPERATORS.put("&&", "AND");
        OPERATORS.put("||", "OR");

        // Punctuation
        PUNCTUATION.put(";", "SEMICOLON");
        PUNCTUATION.put(",", "COMMA");
        PUNCTUATION.put("(", "LPAREN");
        PUNCTUATION.put(")", "RPAREN");
        PUNCTUATION.put("{", "LBRACE");
        PUNCTUATION.put("}", "RBRACE");
        PUNCTUATION.put(".", "DOT");
    }

    void BufferFlush(String buffer, Character buffer_1) {
        if (buffer_1 == null) {
            if (KEYWORDS.containsKey(buffer)) {
                ProcessKeyword(buffer);
            } else if (OPERATORS.containsKey(buffer)) {
                ProcessOperators(buffer);
            } else if (PUNCTUATION.containsKey(buffer)) {
                ProcessPunctuation(buffer);
            } else {
                if(ProcessIdentifier(buffer)){

                }else {
                    ProcessNumber(buffer);
                }
            }


        } else if (buffer_1 != null) {
            if (buffer_1.equals(' ')) {

                if (KEYWORDS.containsKey(buffer)) {
                    ProcessKeyword(buffer);
                } else if (OPERATORS.containsKey(buffer)) {
                    ProcessOperators(buffer);
                } else if (PUNCTUATION.containsKey(buffer)) {
                    ProcessPunctuation(buffer);
                } else {
                    if(ProcessIdentifier(buffer)){

                    }else{
                        ProcessNumber(buffer);
                    }
                }
            } else {
                if (KEYWORDS.containsKey(buffer)) {
                    ProcessKeyword(buffer);
                } else if (OPERATORS.containsKey(buffer)) {
                    ProcessOperators(buffer);
                } else if (PUNCTUATION.containsKey(buffer)) {
                    ProcessPunctuation(buffer);
                } else {
                    if(ProcessIdentifier(buffer)){

                    }else {
                        ProcessNumber(buffer);
                    }
                }

                ProcessPunctuation(buffer_1.toString());
            }

        } else if (buffer_1 == ';') {
            ArrayList<String> TokenForHash = new ArrayList<>();
            ArrayList<String> UserTokeForHash = new ArrayList<>();
            HashMap<ArrayList<String>, ArrayList<String>> Statement = new HashMap<>();
            while(!TempStorageUserToken.isEmpty() && !TempStorageToken.isEmpty()){
                TokenForHash.add(TempStorageToken.poll());
                UserTokeForHash.add(TempStorageUserToken.poll());
            }
            Statement.put(TokenForHash, UserTokeForHash);
            Program.put(lineCounter, Statement);
            lineCounter++;
        } else {

        }
    }

    void ProcessNumber(String number){
        try {
            int x = Integer.parseInt(number);
            TempStorageToken.offer("NUMBER_INT");
            TempStorageUserToken.offer(number);
        }catch (NumberFormatException e){
            try{
                float x = Float.parseFloat(number);
                TempStorageToken.offer("NUMBER_Float");
                TempStorageUserToken.offer(number);
            }catch (NumberFormatException n){
                System.out.println(n);
            }
        }
    }

    void ProcessKeyword(String keyword) {
        TempStorageToken.offer(KEYWORDS.get(keyword));
        TempStorageUserToken.offer(keyword);
    }

    void ProcessOperators(String operators) {
        TempStorageToken.offer(OPERATORS.get(operators));
        TempStorageUserToken.offer(operators);
    }

    void ProcessPunctuation(String punctuation) {
        TempStorageToken.offer(OPERATORS.get(punctuation));
        TempStorageUserToken.offer(punctuation);
    }

    boolean ProcessIdentifier(String Identifier) {
        for(int i = 0; i < Identifier.length(); i++){
            String s = String.valueOf(Identifier.charAt(i));
            if(i == 0 ){
                if(OPERATORS.containsKey(s) || PUNCTUATION.containsKey(s) || (Character.isDigit(Identifier.charAt(i)))){
                    return false;
                }
            }
            if(OPERATORS.containsKey(s) || PUNCTUATION.containsKey(s)){
                return false;
            }

        }

        TempStorageToken.offer("IDENTIFIER");
        TempStorageUserToken.offer(Identifier);
        return true;



//            if (Character.isDigit(Integer.parseInt(Identifier))){
//                TempStorageToken.offer("NUMBER");
//                TempStorageUserToken.offer(Identifier);
//            }else{
//                TempStorageToken.offer("IDENTIFIER");
//                TempStorageUserToken.offer(Identifier);
//            }
//        try {
//            int x = Integer.parseInt(Identifier);
//            TempStorageToken.offer("NUMBER_INT");
//            TempStorageUserToken.offer(Identifier);
//        } catch (NumberFormatException e) {
//            try {
//                float x = Float.parseFloat(Identifier);
//                TempStorageToken.offer("NUMBER_FLOAT");
//                TempStorageUserToken.offer(Identifier);
//            } catch (NumberFormatException f) {
//                TempStorageToken.offer("IDENTIFIER");
//                TempStorageUserToken.offer(Identifier);
//            }
//        }
    }


    Lexer005(String Input) {
        int past = 0;
        int curr = 0;

        while (curr < Input.length()) {
            if (PUNCTUATION.containsKey(String.valueOf(Input.charAt(curr))) || (Input.charAt(curr)) == ' ' || curr == Input.length() - 1) {
                if (curr == Input.length() - 1) {
                    BufferFlush(Input.substring(past, curr + 1), null);
                } else {
                    BufferFlush(Input.substring(past, curr), Input.charAt(curr));
                }
                past = curr+1;
                curr = past +1;
            } else if (Character.isLetterOrDigit(Input.charAt(curr))) {
                curr++;
            }
        }
    }
}