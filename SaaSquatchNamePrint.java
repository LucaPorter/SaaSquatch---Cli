/**
 * Name: Luca Porter
 * Date: May 12, 2026
 * Description: Prints the Company name for SaaSquatch (division of impact.com)
 **/

import picocli.CommandLine;
import picocli.CommandLine.Command;

@Command(name = "saasquatch-cli", description = "Prints the company name!")
public class SaaSquatchNamePrint implements Runnable {

    @Override
    public void run() {
        System.out.println("SaaSquatch (Victoria division of impact.com)");
    }

    public static void main(String[] args) {
        new CommandLine(new SaaSquatchNamePrint()).execute(args);
    }
}
