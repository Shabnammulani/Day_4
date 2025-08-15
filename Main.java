package Day4;

public class Main {

	public static void main(String[] args) {
		Playable audioPlayable = new AudioPlayer();
        Recordable audioRecordable = (Recordable) audioPlayable;
        audioPlayable.play();
        audioRecordable.record();
        System.out.println();

        
        Playable videoPlayable = new VideoPlayer();
        Streamable videoStreamable = (Streamable) videoPlayable;
        videoPlayable.play();
        videoStreamable.stream();
        System.out.println();

       
        Recordable cameraRecordable = new Camera();
        Streamable cameraStreamable = (Streamable) cameraRecordable;
        cameraRecordable.record();
        cameraStreamable.stream();
	}
}
