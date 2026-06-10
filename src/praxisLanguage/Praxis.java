package praxisLanguage;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.List;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.charset.Charset;

public class Praxis {
	
private static boolean hadError= false;

public static void main(String args[]) throws IOException {
	if(args.length>1) {
		System.out.println("Usage: jPrax [Script]");
		System.exit(64);
	}else if(args.length==1) {
		runFile(args[0]);
	}else {
		runPrompt();
	}
}

private static void runFile(String path) throws IOException {
	byte[] bytes = Files.readAllBytes(Paths.get(path));
	run(new String(bytes, Charset.defaultCharset()));
	if(hadError) {
		System.exit(65);
	}
}

private static void runPrompt() throws IOException{
	InputStreamReader input = new InputStreamReader(System.in);
	BufferedReader reader = new BufferedReader(input);
	
	for(;;) {
		System.out.print("> ");
		String line = reader.readLine();
		if(line==null) break;
		run(line);
		hadError = false;
	}
}
private static void run(String line) throws IOException{
	Scanner scanner = new Scanner(line);
	List<Token> tokens = scanner.scanTokens();
	
	for(Token t: tokens) {
		System.out.println(t);
	}
	
}

public static void error(int line, String message) {
	report(line,"",message);
}

public static void report(int line, String where, String message) {
	System.out.println("[line "+line+"] Error"+ where+": "+message);
	
	hadError= true;
}

}
