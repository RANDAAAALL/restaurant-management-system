package rsm;

//Libraries
import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                ProgressBar frame = new ProgressBar();
                frame.setLocationRelativeTo(null);
                frame.setResizable(false);
                frame.setVisible(true);

                SwingWorker<Void, Integer> worker = new SwingWorker<>() {
                    @Override
                    protected Void doInBackground() {
                        for (int i = 0; i <= 100; i++) {
                            try {
                                Thread.sleep(50);
                                publish(i);
                                frame.loadingPercent(i);
                                if(i == 25) {
                                	frame.ProgressBar_WaitLabel.setText("Little more...");
                                }
                                else if(i == 50) {
                                	frame.ProgressBar_WaitLabel.setText("Half of it...");
                                }
                                else if(i == 75) {
                                	frame.ProgressBar_WaitLabel.setText("25% left...");
                                }
                                else if(i == 99) {
                                	frame.ProgressBar_WaitLabel.setText("Done...");
                                }
                                
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                            
                        }
                        return null;
                    }

                    @Override
                    protected void process(java.util.List<Integer> chunks) {
                        for (int value : chunks) {
                            frame.progressBar.setValue(value);
                            frame.loadingPercent(value);
                        }
                    }

                    @Override
                    protected void done() {
                        frame.dispose();
                        Category c = new Category();
                        c.setLocationRelativeTo(null);
                        c.setResizable(false);
                        c.setVisible(true);
                    }
                };

                worker.execute();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}
