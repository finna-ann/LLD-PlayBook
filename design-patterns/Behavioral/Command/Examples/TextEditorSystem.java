package Behavioral.Command.Examples;

interface EditorCommand{
    void execute();
}

class TextEditor{
    void bold(){
        System.out.println("Text edited in bold");
    }

    void italic(){
        System.out.println("Text edited in italic");
    }

    void underline(){
        System.out.println("Text edited in underline");
    }
}

class BoldCommand implements EditorCommand{
    private final TextEditor textEditor;

    public BoldCommand(TextEditor textEditor){
        this.textEditor= textEditor;
    }

    @Override
    public void execute(){
        textEditor.bold();
    }
}

class ItalicCommand implements EditorCommand{
    private final TextEditor textEditor;

    public ItalicCommand(TextEditor textEditor){
        this.textEditor= textEditor;
    }

    @Override
    public void execute(){
        textEditor.italic();
    }
}

class UnderlineCommand implements EditorCommand{
    private final TextEditor textEditor;

    public UnderlineCommand(TextEditor textEditor){
        this.textEditor= textEditor;
    }

    @Override
    public void execute(){
        textEditor.underline();
    }
}

class MacroCommand implements EditorCommand{
    private final EditorCommand[] editorCommands;

    public MacroCommand(EditorCommand ...editorCommands){
        this.editorCommands = editorCommands;
    }

    @Override
    public void execute(){
        for(EditorCommand editorCommand:editorCommands){
            editorCommand.execute();
        }
    }
}

public class TextEditorSystem {
    static void main(String[] args) {
        TextEditor textEditor = new TextEditor();
        EditorCommand boldCommand = new BoldCommand(textEditor);
        boldCommand.execute();

        EditorCommand formatSelectionCommand = new MacroCommand(new BoldCommand(textEditor), new ItalicCommand(textEditor)); //Bold + Italic
        formatSelectionCommand.execute();
    }
}
