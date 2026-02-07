import Controller.RumourController;
import Model.DataService;
import View.*;

import javax.swing.*;
import java.awt.*;

public class main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Rumour Tracking System (MVC Exam)");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(900, 600);

            // Model
            DataService dataService = new DataService();

            // Views Setup with CardLayout
            CardLayout cardLayout = new CardLayout();
            JPanel mainPanel = new JPanel(cardLayout);

            RumourListView listView = new RumourListView();
            RumourDetailView detailView = new RumourDetailView();
            SummaryView summaryView = new SummaryView();
            ReportHistoryView historyView = new ReportHistoryView();

            // Tabbed Pane for main navigation (Separating Summary View as requested)
            JTabbedPane tabbedPane = new JTabbedPane();
            
            // Container for List flow
            JPanel listFlowPanel = new JPanel(cardLayout);
            listFlowPanel.add(listView, "LIST");
            listFlowPanel.add(detailView, "DETAIL");

            tabbedPane.addTab("Rumours List", listFlowPanel);
            tabbedPane.addTab("Report History", historyView);
            tabbedPane.addTab("Summary Dashboard", summaryView);

            // Controller
            RumourController controller = new RumourController(
                dataService, listFlowPanel, cardLayout, listView, detailView, summaryView, historyView
            );
            
            // Initial Data Load
            controller.refreshAllViews();

            // Listen to tab change to refresh summary
            tabbedPane.addChangeListener(e -> controller.refreshAllViews());

            frame.add(tabbedPane);
            frame.setVisible(true);
        });
    }
}