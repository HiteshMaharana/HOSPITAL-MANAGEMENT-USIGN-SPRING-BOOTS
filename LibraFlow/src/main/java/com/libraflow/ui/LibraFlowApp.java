package com.libraflow.ui;

import com.libraflow.model.Book;
import com.libraflow.model.IssuedBook;
import com.libraflow.model.Member;
import com.libraflow.service.LibraryService;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.util.List;

public class LibraFlowApp extends JFrame {

    // ─── Color Palette (SkillSet-inspired) ───────────────────────────────────
    static final Color BG_SIDEBAR   = new Color(250, 250, 255);
    static final Color BG_MAIN      = new Color(245, 246, 252);
    static final Color ACCENT_PURPLE = new Color(124, 108, 247);
    static final Color ACCENT_PINK   = new Color(255, 107, 157);
    static final Color ACCENT_TEAL   = new Color(78, 205, 196);
    static final Color ACCENT_ORANGE = new Color(255, 179, 71);
    static final Color TEXT_DARK     = new Color(30, 30, 60);
    static final Color TEXT_GRAY     = new Color(120, 120, 160);
    static final Color WHITE         = Color.WHITE;
    static final Color CARD_SHADOW   = new Color(124, 108, 247, 30);
    static final Color SIDEBAR_ACTIVE = new Color(124, 108, 247, 15);

    // ─── Fonts ────────────────────────────────────────────────────────────────
    static final Font FONT_TITLE  = new Font("Segoe UI", Font.BOLD, 22);
    static final Font FONT_HEADER = new Font("Segoe UI", Font.BOLD, 16);
    static final Font FONT_LABEL  = new Font("Segoe UI", Font.PLAIN, 13);
    static final Font FONT_SMALL  = new Font("Segoe UI", Font.PLAIN, 11);
    static final Font FONT_NAV    = new Font("Segoe UI", Font.PLAIN, 13);
    static final Font FONT_BOLD   = new Font("Segoe UI", Font.BOLD, 13);

    private final LibraryService service = new LibraryService();
    private JPanel contentPanel;
    private String activeNav = "Dashboard";

    public LibraFlowApp() {
        setTitle("LibraFlow — Library Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 750);
        setMinimumSize(new Dimension(1000, 650));
        setLocationRelativeTo(null);
        setBackground(BG_MAIN);

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        buildUI();
        setVisible(true);
    }

    // ═══════════════════════════════════════════════════════════════════════════
    //  MAIN LAYOUT
    // ═══════════════════════════════════════════════════════════════════════════
    private void buildUI() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(BG_MAIN);

        root.add(buildSidebar(), BorderLayout.WEST);
        root.add(buildTopBar(), BorderLayout.NORTH);

        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(BG_MAIN);
        contentPanel.setBorder(new EmptyBorder(20, 24, 20, 24));
        showDashboard();

        root.add(contentPanel, BorderLayout.CENTER);
        setContentPane(root);
    }

    // ═══════════════════════════════════════════════════════════════════════════
    //  SIDEBAR
    // ═══════════════════════════════════════════════════════════════════════════
    private JPanel buildSidebar() {
        JPanel sidebar = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                // Right border line
                g2.setColor(new Color(230, 228, 248));
                g2.drawLine(getWidth() - 1, 0, getWidth() - 1, getHeight());
            }
        };
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setBackground(BG_SIDEBAR);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(0, 0, 0, 0));

        // Logo
        JPanel logoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 20));
        logoPanel.setBackground(BG_SIDEBAR);
        logoPanel.setMaximumSize(new Dimension(220, 70));

        JLabel logoIcon = new JLabel("≡") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(ACCENT_PURPLE);
                g2.fillRoundRect(0, 0, 28, 28, 8, 8);
                g2.setColor(WHITE);
                g2.setFont(new Font("Segoe UI", Font.BOLD, 14));
                g2.drawString("LF", 5, 19);
            }
            { setPreferredSize(new Dimension(28, 28)); }
        };
        JLabel logoText = new JLabel("LibraFlow");
        logoText.setFont(new Font("Segoe UI", Font.BOLD, 17));
        logoText.setForeground(TEXT_DARK);
        logoPanel.add(logoIcon);
        logoPanel.add(logoText);
        sidebar.add(logoPanel);

        // Divider
        sidebar.add(hDivider());

        // Nav items
        String[][] navItems = {
            {"🏠", "Dashboard"},
            {"📚", "Books"},
            {"👥", "Members"},
            {"📤", "Issue Book"},
            {"📥", "Return Book"},
            {"📋", "Reports"}
        };

        for (String[] item : navItems) {
            sidebar.add(buildNavItem(item[0], item[1]));
        }

        sidebar.add(Box.createVerticalGlue());

        // Upgrade banner
        sidebar.add(buildUpgradeBanner());

        return sidebar;
    }

    private JPanel buildNavItem(String icon, String label) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 18, 10)) {
            @Override
            protected void paintComponent(Graphics g) {
                if (label.equals(activeNav)) {
                    Graphics2D g2 = (Graphics2D) g;
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(SIDEBAR_ACTIVE);
                    g2.fillRoundRect(8, 2, getWidth() - 16, getHeight() - 4, 10, 10);
                    // Active indicator bar
                    g2.setColor(ACCENT_PURPLE);
                    g2.fillRoundRect(0, 8, 4, getHeight() - 16, 4, 4);
                }
                super.paintComponent(g);
            }
        };
        panel.setBackground(BG_SIDEBAR);
        panel.setMaximumSize(new Dimension(220, 44));
        panel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 15));

        JLabel textLabel = new JLabel(label);
        textLabel.setFont(label.equals(activeNav) ? FONT_BOLD : FONT_NAV);
        textLabel.setForeground(label.equals(activeNav) ? ACCENT_PURPLE : TEXT_GRAY);

        panel.add(iconLabel);
        panel.add(textLabel);

        panel.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) {
                if (!label.equals(activeNav)) {
                    panel.setBackground(new Color(240, 238, 255));
                    textLabel.setForeground(TEXT_DARK);
                }
            }
            @Override public void mouseExited(MouseEvent e) {
                panel.setBackground(BG_SIDEBAR);
                textLabel.setForeground(label.equals(activeNav) ? ACCENT_PURPLE : TEXT_GRAY);
            }
            @Override public void mouseClicked(MouseEvent e) {
                activeNav = label;
                navigateTo(label);
            }
        });

        return panel;
    }

    private JPanel buildUpgradeBanner() {
        JPanel banner = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(124, 108, 247), getWidth(), getHeight(), new Color(162, 155, 254));
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
            }
        };
        banner.setLayout(new BoxLayout(banner, BoxLayout.Y_AXIS));
        banner.setBorder(new EmptyBorder(14, 14, 14, 14));
        banner.setMaximumSize(new Dimension(200, 100));
        banner.setOpaque(false);

        JLabel t1 = new JLabel("LibraFlow Pro");
        t1.setFont(FONT_BOLD);
        t1.setForeground(WHITE);
        t1.setAlignmentX(CENTER_ALIGNMENT);

        JLabel t2 = new JLabel("Advanced analytics & more");
        t2.setFont(FONT_SMALL);
        t2.setForeground(new Color(230, 230, 255));
        t2.setAlignmentX(CENTER_ALIGNMENT);

        banner.add(t1);
        banner.add(Box.createVerticalStrut(4));
        banner.add(t2);

        JPanel wrap = new JPanel(new FlowLayout(FlowLayout.CENTER));
        wrap.setBackground(BG_SIDEBAR);
        wrap.setBorder(new EmptyBorder(8, 10, 16, 10));
        wrap.add(banner);
        return wrap;
    }

    // ═══════════════════════════════════════════════════════════════════════════
    //  TOP BAR
    // ═══════════════════════════════════════════════════════════════════════════
    private JPanel buildTopBar() {
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(WHITE);
        topBar.setBorder(BorderFactory.createCompoundBorder(
            new MatteBorder(0, 0, 1, 0, new Color(230, 228, 248)),
            new EmptyBorder(12, 24, 12, 24)
        ));
        topBar.setPreferredSize(new Dimension(0, 60));

        // Search
        JPanel searchBox = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(BG_MAIN);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
            }
        };
        searchBox.setPreferredSize(new Dimension(280, 36));
        searchBox.setOpaque(false);

        JLabel searchIcon = new JLabel("🔍");
        JTextField searchField = new JTextField(16);
        searchField.setBorder(BorderFactory.createEmptyBorder());
        searchField.setBackground(new Color(0, 0, 0, 0));
        searchField.setForeground(TEXT_GRAY);
        searchField.setFont(FONT_LABEL);
        searchField.setText("Search books, members...");
        searchField.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (searchField.getText().equals("Search books, members..."))
                    searchField.setText("");
                searchField.setForeground(TEXT_DARK);
            }
            public void focusLost(FocusEvent e) {
                if (searchField.getText().isEmpty()) {
                    searchField.setText("Search books, members...");
                    searchField.setForeground(TEXT_GRAY);
                }
            }
        });
        searchBox.add(searchIcon);
        searchBox.add(searchField);
        topBar.add(searchBox, BorderLayout.WEST);

        // Right side
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        rightPanel.setBackground(WHITE);

        JLabel liveDot = new JLabel("● LIVE");
        liveDot.setFont(new Font("Segoe UI", Font.BOLD, 11));
        liveDot.setForeground(new Color(255, 80, 80));
        liveDot.setBorder(BorderFactory.createCompoundBorder(
            new RoundBorderLabel(),
            new EmptyBorder(3, 8, 3, 8)
        ));

        JLabel bell = new JLabel("🔔");
        bell.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 16));
        bell.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JLabel avatar = new JLabel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, ACCENT_PURPLE, getWidth(), getHeight(), ACCENT_PINK);
                g2.setPaint(gp);
                g2.fillOval(0, 0, 32, 32);
                g2.setColor(WHITE);
                g2.setFont(new Font("Segoe UI", Font.BOLD, 13));
                g2.drawString("LF", 7, 21);
            }
            { setPreferredSize(new Dimension(32, 32)); }
        };

        rightPanel.add(liveDot);
        rightPanel.add(bell);
        rightPanel.add(avatar);
        topBar.add(rightPanel, BorderLayout.EAST);

        return topBar;
    }

    // ═══════════════════════════════════════════════════════════════════════════
    //  NAVIGATION
    // ═══════════════════════════════════════════════════════════════════════════
    private void navigateTo(String page) {
        contentPanel.removeAll();
        switch (page) {
            case "Dashboard" -> showDashboard();
            case "Books"     -> showBooks();
            case "Members"   -> showMembers();
            case "Issue Book" -> showIssueBook();
            case "Return Book" -> showReturnBook();
            case "Reports"   -> showReports();
        }
        contentPanel.revalidate();
        contentPanel.repaint();
        // Rebuild sidebar to update active state
        getContentPane().remove(((BorderLayout) getContentPane().getLayout())
            .getLayoutComponent(BorderLayout.WEST));
        getContentPane().add(buildSidebar(), BorderLayout.WEST);
        getContentPane().revalidate();
        getContentPane().repaint();
    }

    // ═══════════════════════════════════════════════════════════════════════════
    //  DASHBOARD PAGE
    // ═══════════════════════════════════════════════════════════════════════════
    private void showDashboard() {
        JPanel page = new JPanel(new BorderLayout(0, 20));
        page.setBackground(BG_MAIN);

        // Hero banner
        page.add(buildHeroBanner(), BorderLayout.NORTH);

        // Stats + recent
        JPanel body = new JPanel(new BorderLayout(20, 0));
        body.setBackground(BG_MAIN);

        // Left: stats grid + recent books
        JPanel left = new JPanel(new BorderLayout(0, 20));
        left.setBackground(BG_MAIN);

        JPanel statsGrid = new JPanel(new GridLayout(2, 2, 16, 16));
        statsGrid.setBackground(BG_MAIN);
        statsGrid.add(buildStatCard("📚", "Total Books", String.valueOf(service.getTotalBooks()), ACCENT_PURPLE));
        statsGrid.add(buildStatCard("✅", "Available", String.valueOf(service.getAvailableBookCount()), ACCENT_TEAL));
        statsGrid.add(buildStatCard("👥", "Members", String.valueOf(service.getTotalMembers()), ACCENT_ORANGE));
        statsGrid.add(buildStatCard("⚠️", "Overdue", String.valueOf(service.getOverdueCount()), ACCENT_PINK));
        left.add(statsGrid, BorderLayout.NORTH);

        // Recent issues table
        JPanel recentPanel = buildCard("Recent Issues", buildIssuesMiniTable());
        left.add(recentPanel, BorderLayout.CENTER);
        body.add(left, BorderLayout.CENTER);

        // Right: quick actions
        body.add(buildQuickActions(), BorderLayout.EAST);

        page.add(body, BorderLayout.CENTER);
        contentPanel.add(page, BorderLayout.CENTER);
    }

    private JPanel buildHeroBanner() {
        JPanel banner = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(124, 108, 247), getWidth(), getHeight(), new Color(162, 100, 210));
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 18, 18);
                // Decorative circles
                g2.setColor(new Color(255, 255, 255, 20));
                g2.fillOval(getWidth() - 120, -30, 180, 180);
                g2.fillOval(getWidth() - 60, 20, 80, 80);
            }
        };
        banner.setPreferredSize(new Dimension(0, 120));
        banner.setBorder(new EmptyBorder(20, 28, 20, 28));
        banner.setOpaque(false);

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);

        JLabel greeting = new JLabel("Welcome to LibraFlow 👋");
        greeting.setFont(new Font("Segoe UI", Font.BOLD, 20));
        greeting.setForeground(WHITE);

        JLabel sub = new JLabel("Your library management hub — organized, simple, and powerful.");
        sub.setFont(FONT_LABEL);
        sub.setForeground(new Color(220, 215, 255));

        JButton learnMore = buildPillButton("Manage Books →", WHITE, ACCENT_PURPLE);
        learnMore.addActionListener(e -> { activeNav = "Books"; navigateTo("Books"); });

        textPanel.add(greeting);
        textPanel.add(Box.createVerticalStrut(6));
        textPanel.add(sub);
        textPanel.add(Box.createVerticalStrut(14));
        textPanel.add(learnMore);

        banner.add(textPanel, BorderLayout.WEST);
        return banner;
    }

    private JPanel buildStatCard(String icon, String label, String value, Color accent) {
        JPanel card = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(WHITE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
                // Left accent stripe
                g2.setColor(accent);
                g2.fillRoundRect(0, 0, 5, getHeight(), 4, 4);
                // Subtle shadow
                g2.setColor(new Color(0, 0, 0, 10));
                g2.fillRoundRect(2, 4, getWidth() - 2, getHeight(), 14, 14);
            }
        };
        card.setOpaque(false);
        card.setBorder(new EmptyBorder(16, 18, 16, 18));
        card.setPreferredSize(new Dimension(0, 90));

        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 22));

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        valueLabel.setForeground(TEXT_DARK);

        JLabel labelLabel = new JLabel(label);
        labelLabel.setFont(FONT_SMALL);
        labelLabel.setForeground(TEXT_GRAY);

        textPanel.add(valueLabel);
        textPanel.add(labelLabel);

        card.add(iconLabel, BorderLayout.WEST);
        card.add(textPanel, BorderLayout.CENTER);
        return card;
    }

    private JScrollPane buildIssuesMiniTable() {
        String[] cols = {"Book Title", "Member", "Due Date", "Status"};
        List<IssuedBook> issues = service.getAllActiveIssues();
        Object[][] data = new Object[Math.min(issues.size(), 8)][4];
        for (int i = 0; i < data.length; i++) {
            IssuedBook ib = issues.get(i);
            data[i][0] = truncate(ib.getBook().getTitle(), 28);
            data[i][1] = truncate(ib.getMember().getName(), 20);
            data[i][2] = ib.getDueDate().toString();
            data[i][3] = ib.isOverdue() ? "⚠ Overdue" : "✓ Active";
        }
        return buildStyledTable(cols, data);
    }

    private JPanel buildQuickActions() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(BG_MAIN);
        panel.setPreferredSize(new Dimension(220, 0));

        JLabel title = new JLabel("Quick Actions");
        title.setFont(FONT_HEADER);
        title.setForeground(TEXT_DARK);
        title.setBorder(new EmptyBorder(0, 0, 12, 0));
        panel.add(title);

        String[][] actions = {
            {"📚", "Add Book", "Books"},
            {"👤", "Register Member", "Members"},
            {"📤", "Issue Book", "Issue Book"},
            {"📥", "Return Book", "Return Book"}
        };

        for (String[] a : actions) {
            JPanel btn = buildActionButton(a[0], a[1], a[2]);
            panel.add(btn);
            panel.add(Box.createVerticalStrut(10));
        }

        return panel;
    }

    private JPanel buildActionButton(String icon, String label, String target) {
        JPanel btn = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 10)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(WHITE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
            }
        };
        btn.setOpaque(false);
        btn.setMaximumSize(new Dimension(220, 44));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JLabel ico = new JLabel(icon);
        ico.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 16));
        JLabel lbl = new JLabel(label);
        lbl.setFont(FONT_NAV);
        lbl.setForeground(TEXT_DARK);
        btn.add(ico);
        btn.add(lbl);

        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(new Color(240, 238, 255));
                lbl.setForeground(ACCENT_PURPLE);
            }
            public void mouseExited(MouseEvent e) {
                btn.setBackground(WHITE);
                lbl.setForeground(TEXT_DARK);
            }
            public void mouseClicked(MouseEvent e) {
                activeNav = target;
                navigateTo(target);
            }
        });
        return btn;
    }

    // ═══════════════════════════════════════════════════════════════════════════
    //  BOOKS PAGE
    // ═══════════════════════════════════════════════════════════════════════════
    private void showBooks() {
        JPanel page = new JPanel(new BorderLayout(0, 16));
        page.setBackground(BG_MAIN);

        // Header row
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BG_MAIN);
        JLabel title = new JLabel("Books Library");
        title.setFont(FONT_TITLE);
        title.setForeground(TEXT_DARK);
        header.add(title, BorderLayout.WEST);

        JButton addBtn = buildPillButton("+ Add Book", WHITE, ACCENT_PURPLE);
        addBtn.addActionListener(e -> showAddBookDialog());
        header.add(addBtn, BorderLayout.EAST);
        page.add(header, BorderLayout.NORTH);

        // Search bar
        JPanel searchRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        searchRow.setBackground(BG_MAIN);
        JTextField searchField = buildSearchField("Search by title or author...");
        JButton searchBtn = buildPillButton("Search", WHITE, ACCENT_TEAL);
        searchRow.add(searchField);
        searchRow.add(Box.createHorizontalStrut(10));
        searchRow.add(searchBtn);

        // Table
        String[] cols = {"ID", "Title", "Author", "Category", "ISBN", "Available", "Total"};
        JScrollPane[] tableHolder = {buildBooksTable(service.getAllBooks(), cols)};

        searchBtn.addActionListener(e -> {
            String kw = searchField.getText().trim();
            List<Book> results = kw.isEmpty() || kw.equals("Search by title or author...")
                    ? service.getAllBooks() : service.searchBooks(kw);
            page.remove(tableHolder[0]);
            tableHolder[0] = buildBooksTable(results, cols);
            page.add(tableHolder[0], BorderLayout.CENTER);
            page.revalidate();
            page.repaint();
        });
        searchField.addActionListener(searchBtn.getActionListeners()[0]);

        JPanel topSection = new JPanel(new BorderLayout(0, 10));
        topSection.setBackground(BG_MAIN);
        topSection.add(header, BorderLayout.NORTH);
        topSection.add(searchRow, BorderLayout.CENTER);

        page.add(topSection, BorderLayout.NORTH);
        page.add(tableHolder[0], BorderLayout.CENTER);
        contentPanel.add(page, BorderLayout.CENTER);
    }

    private JScrollPane buildBooksTable(List<Book> books, String[] cols) {
        Object[][] data = new Object[books.size()][7];
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            data[i] = new Object[]{b.getId(), truncate(b.getTitle(), 35), truncate(b.getAuthor(), 25),
                b.getCategory(), b.getIsbn(), b.getAvailableCopies(), b.getTotalCopies()};
        }
        return buildStyledTable(cols, data);
    }

    private void showAddBookDialog() {
        JDialog dlg = buildDialog("Add New Book", 460, 480);
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(WHITE);
        form.setBorder(new EmptyBorder(20, 24, 20, 24));
        GridBagConstraints gc = new GridBagConstraints();
        gc.fill = GridBagConstraints.HORIZONTAL;
        gc.insets = new Insets(6, 0, 6, 0);
        gc.weightx = 1;

        JTextField titleField   = buildFormField("Book Title *");
        JTextField authorField  = buildFormField("Author *");
        JTextField isbnField    = buildFormField("ISBN");
        JTextField categoryField= buildFormField("Category (e.g. Science)");
        JTextField publisherField=buildFormField("Publisher");
        JTextField yearField    = buildFormField("Year Published");
        JTextField copiesField  = buildFormField("Number of Copies *");

        JLabel[] labels = {new JLabel("Title"), new JLabel("Author"), new JLabel("ISBN"),
            new JLabel("Category"), new JLabel("Publisher"), new JLabel("Year"), new JLabel("Copies")};
        JTextField[] fields = {titleField, authorField, isbnField, categoryField, publisherField, yearField, copiesField};

        for (int i = 0; i < labels.length; i++) {
            labels[i].setFont(FONT_BOLD);
            labels[i].setForeground(TEXT_DARK);
            gc.gridy = i * 2; gc.gridx = 0;
            form.add(labels[i], gc);
            gc.gridy = i * 2 + 1;
            form.add(fields[i], gc);
        }

        JButton saveBtn = buildPillButton("Save Book", WHITE, ACCENT_PURPLE);
        saveBtn.setPreferredSize(new Dimension(200, 38));
        gc.gridy = labels.length * 2 + 1; gc.gridx = 0;
        gc.anchor = GridBagConstraints.CENTER;
        form.add(saveBtn, gc);

        saveBtn.addActionListener(e -> {
            try {
                String title  = titleField.getText().trim();
                String author = authorField.getText().trim();
                String isbn   = isbnField.getText().trim();
                String cat    = categoryField.getText().trim();
                String pub    = publisherField.getText().trim();
                String yearStr= yearField.getText().trim();
                String copStr = copiesField.getText().trim();

                if (title.isEmpty() || author.isEmpty() || copStr.isEmpty()) {
                    showError(dlg, "Title, Author, and Copies are required.");
                    return;
                }
                Integer year  = yearStr.isEmpty() ? null : Integer.parseInt(yearStr);
                int copies    = Integer.parseInt(copStr);

                service.addBook(title, author, isbn.isEmpty() ? null : isbn,
                        cat.isEmpty() ? "General" : cat,
                        pub.isEmpty() ? null : pub, year, copies);
                dlg.dispose();
                showSuccess("Book added successfully!");
                navigateTo("Books");
            } catch (NumberFormatException ex) {
                showError(dlg, "Year and Copies must be valid numbers.");
            } catch (Exception ex) {
                showError(dlg, ex.getMessage());
            }
        });

        dlg.add(new JScrollPane(form));
        dlg.setVisible(true);
    }

    // ═══════════════════════════════════════════════════════════════════════════
    //  MEMBERS PAGE
    // ═══════════════════════════════════════════════════════════════════════════
    private void showMembers() {
        JPanel page = new JPanel(new BorderLayout(0, 16));
        page.setBackground(BG_MAIN);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BG_MAIN);
        JLabel title = new JLabel("Members");
        title.setFont(FONT_TITLE);
        title.setForeground(TEXT_DARK);

        JButton addBtn = buildPillButton("+ Register Member", WHITE, ACCENT_ORANGE);
        addBtn.addActionListener(e -> showRegisterMemberDialog());
        header.add(title, BorderLayout.WEST);
        header.add(addBtn, BorderLayout.EAST);

        JPanel searchRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        searchRow.setBackground(BG_MAIN);
        JTextField searchField = buildSearchField("Search by name or ID...");
        JButton searchBtn = buildPillButton("Search", WHITE, ACCENT_ORANGE);
        searchRow.add(searchField);
        searchRow.add(Box.createHorizontalStrut(10));
        searchRow.add(searchBtn);

        String[] cols = {"Member ID", "Name", "Email", "Phone", "Membership", "Join Date", "Status"};
        JScrollPane[] tableHolder = {buildMembersTable(service.getAllMembers(), cols)};

        searchBtn.addActionListener(e -> {
            String kw = searchField.getText().trim();
            List<Member> results = kw.isEmpty() || kw.equals("Search by name or ID...")
                    ? service.getAllMembers() : service.searchMembers(kw);
            page.remove(tableHolder[0]);
            tableHolder[0] = buildMembersTable(results, cols);
            page.add(tableHolder[0], BorderLayout.CENTER);
            page.revalidate(); page.repaint();
        });

        JPanel topSection = new JPanel(new BorderLayout(0, 10));
        topSection.setBackground(BG_MAIN);
        topSection.add(header, BorderLayout.NORTH);
        topSection.add(searchRow, BorderLayout.CENTER);

        page.add(topSection, BorderLayout.NORTH);
        page.add(tableHolder[0], BorderLayout.CENTER);
        contentPanel.add(page, BorderLayout.CENTER);
    }

    private JScrollPane buildMembersTable(List<Member> members, String[] cols) {
        Object[][] data = new Object[members.size()][7];
        for (int i = 0; i < members.size(); i++) {
            Member m = members.get(i);
            data[i] = new Object[]{m.getMemberId(), m.getName(), m.getEmail(), m.getPhone(),
                m.getMembershipType(), m.getJoinDate(), m.isActive() ? "✓ Active" : "Inactive"};
        }
        return buildStyledTable(cols, data);
    }

    private void showRegisterMemberDialog() {
        JDialog dlg = buildDialog("Register New Member", 440, 380);
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(WHITE);
        form.setBorder(new EmptyBorder(20, 24, 20, 24));
        GridBagConstraints gc = new GridBagConstraints();
        gc.fill = GridBagConstraints.HORIZONTAL;
        gc.insets = new Insets(6, 0, 6, 0);
        gc.weightx = 1;

        JTextField nameField    = buildFormField("Full Name *");
        JTextField emailField   = buildFormField("Email Address *");
        JTextField phoneField   = buildFormField("Phone Number");
        JTextField addressField = buildFormField("Address");

        Object[][] rows = {{"Name", nameField}, {"Email", emailField},
                           {"Phone", phoneField}, {"Address", addressField}};
        for (int i = 0; i < rows.length; i++) {
            JLabel lbl = new JLabel((String)rows[i][0]);
            lbl.setFont(FONT_BOLD); lbl.setForeground(TEXT_DARK);
            gc.gridy = i * 2; form.add(lbl, gc);
            gc.gridy = i * 2 + 1; form.add((JComponent)rows[i][1], gc);
        }

        JButton saveBtn = buildPillButton("Register Member", WHITE, ACCENT_ORANGE);
        saveBtn.setPreferredSize(new Dimension(200, 38));
        gc.gridy = rows.length * 2 + 1; gc.anchor = GridBagConstraints.CENTER;
        form.add(saveBtn, gc);

        saveBtn.addActionListener(e -> {
            try {
                String name  = nameField.getText().trim();
                String email = emailField.getText().trim();
                String phone = phoneField.getText().trim();
                String addr  = addressField.getText().trim();
                if (name.isEmpty()) { showError(dlg, "Name is required."); return; }
                Member m = service.registerMember(name, email.isEmpty() ? null : email,
                        phone.isEmpty() ? null : phone, addr.isEmpty() ? null : addr);
                dlg.dispose();
                showSuccess("Member registered! ID: " + m.getMemberId());
                navigateTo("Members");
            } catch (Exception ex) { showError(dlg, ex.getMessage()); }
        });

        dlg.add(form);
        dlg.setVisible(true);
    }

    // ═══════════════════════════════════════════════════════════════════════════
    //  ISSUE BOOK PAGE
    // ═══════════════════════════════════════════════════════════════════════════
    private void showIssueBook() {
        JPanel page = new JPanel(new BorderLayout(0, 20));
        page.setBackground(BG_MAIN);

        JLabel title = new JLabel("Issue Book");
        title.setFont(FONT_TITLE);
        title.setForeground(TEXT_DARK);
        page.add(title, BorderLayout.NORTH);

        JPanel formCard = new JPanel(new GridBagLayout()) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(WHITE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
            }
        };
        formCard.setOpaque(false);
        formCard.setBorder(new EmptyBorder(28, 32, 28, 32));
        formCard.setMaximumSize(new Dimension(500, 260));

        GridBagConstraints gc = new GridBagConstraints();
        gc.fill = GridBagConstraints.HORIZONTAL;
        gc.insets = new Insets(8, 0, 8, 0);
        gc.weightx = 1;

        JTextField bookIdField   = buildFormField("Enter Book ID");
        JTextField memberIdField = buildFormField("Enter Member ID (e.g. LF0001)");

        JLabel bookLbl = new JLabel("Book ID");
        bookLbl.setFont(FONT_BOLD); bookLbl.setForeground(TEXT_DARK);
        JLabel memberLbl = new JLabel("Member ID");
        memberLbl.setFont(FONT_BOLD); memberLbl.setForeground(TEXT_DARK);

        JLabel infoLabel = new JLabel(" ");
        infoLabel.setFont(FONT_SMALL);
        infoLabel.setForeground(ACCENT_TEAL);

        gc.gridy = 0; formCard.add(bookLbl, gc);
        gc.gridy = 1; formCard.add(bookIdField, gc);
        gc.gridy = 2; formCard.add(memberLbl, gc);
        gc.gridy = 3; formCard.add(memberIdField, gc);
        gc.gridy = 4; formCard.add(infoLabel, gc);

        // Show book info on typing
        bookIdField.addFocusListener(new FocusAdapter() {
            public void focusLost(FocusEvent e) {
                try {
                    Long id = Long.parseLong(bookIdField.getText().trim());
                    service.getBookById(id).ifPresentOrElse(
                        b -> infoLabel.setText("📚 " + b.getTitle() + " — " + b.getAvailableCopies() + " available"),
                        () -> infoLabel.setText("Book not found")
                    );
                } catch (Exception ex) { infoLabel.setText(""); }
            }
        });

        JButton issueBtn = buildPillButton("Issue Book →", WHITE, ACCENT_PURPLE);
        issueBtn.setPreferredSize(new Dimension(200, 40));
        gc.gridy = 5; gc.anchor = GridBagConstraints.CENTER;
        formCard.add(issueBtn, gc);

        issueBtn.addActionListener(e -> {
            try {
                Long bookId = Long.parseLong(bookIdField.getText().trim());
                String memberId = memberIdField.getText().trim().toUpperCase();
                IssuedBook ib = service.issueBook(bookId, memberId);
                showSuccess(String.format("Book issued!\n'%s' → %s\nDue: %s",
                        ib.getBook().getTitle(), ib.getMember().getName(), ib.getDueDate()));
                bookIdField.setText(""); memberIdField.setText(""); infoLabel.setText(" ");
                navigateTo("Issue Book");
            } catch (NumberFormatException ex) {
                showError(page, "Book ID must be a number.");
            } catch (Exception ex) {
                showError(page, ex.getMessage());
            }
        });

        // Also show current issues table
        JPanel tablePanel = buildCard("Currently Issued Books", buildIssuesMiniTable());

        JPanel centerPanel = new JPanel(new BorderLayout(0, 20));
        centerPanel.setBackground(BG_MAIN);
        centerPanel.add(formCard, BorderLayout.NORTH);
        centerPanel.add(tablePanel, BorderLayout.CENTER);

        page.add(centerPanel, BorderLayout.CENTER);
        contentPanel.add(page, BorderLayout.CENTER);
    }

    // ═══════════════════════════════════════════════════════════════════════════
    //  RETURN BOOK PAGE
    // ═══════════════════════════════════════════════════════════════════════════
    private void showReturnBook() {
        JPanel page = new JPanel(new BorderLayout(0, 20));
        page.setBackground(BG_MAIN);

        JLabel title = new JLabel("Return Book");
        title.setFont(FONT_TITLE);
        title.setForeground(TEXT_DARK);
        page.add(title, BorderLayout.NORTH);

        JPanel formCard = new JPanel(new GridBagLayout()) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(WHITE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
            }
        };
        formCard.setOpaque(false);
        formCard.setBorder(new EmptyBorder(28, 32, 28, 32));

        GridBagConstraints gc = new GridBagConstraints();
        gc.fill = GridBagConstraints.HORIZONTAL;
        gc.insets = new Insets(8, 0, 8, 0);
        gc.weightx = 1;

        JTextField issueIdField = buildFormField("Enter Issue Record ID");
        JLabel issueIdLbl = new JLabel("Issue Record ID");
        issueIdLbl.setFont(FONT_BOLD); issueIdLbl.setForeground(TEXT_DARK);

        JLabel previewLabel = new JLabel(" ");
        previewLabel.setFont(FONT_SMALL);
        previewLabel.setForeground(TEXT_GRAY);

        issueIdField.addFocusListener(new FocusAdapter() {
            public void focusLost(FocusEvent e) {
                try {
                    long id = Long.parseLong(issueIdField.getText().trim());
                    service.getAllActiveIssues().stream()
                        .filter(ib -> ib.getId() == id)
                        .findFirst()
                        .ifPresentOrElse(
                            ib -> previewLabel.setText("📚 " + ib.getBook().getTitle() + " | 👤 " + ib.getMember().getName() +
                                    " | Fine: ₹" + String.format("%.2f", ib.calculateFine())),
                            () -> previewLabel.setText("Issue record not found or already returned.")
                        );
                } catch (Exception ex) { previewLabel.setText(""); }
            }
        });

        JButton returnBtn = buildPillButton("Process Return →", WHITE, ACCENT_TEAL);
        returnBtn.setPreferredSize(new Dimension(200, 40));

        gc.gridy = 0; formCard.add(issueIdLbl, gc);
        gc.gridy = 1; formCard.add(issueIdField, gc);
        gc.gridy = 2; formCard.add(previewLabel, gc);
        gc.gridy = 3; gc.anchor = GridBagConstraints.CENTER;
        formCard.add(returnBtn, gc);

        returnBtn.addActionListener(e -> {
            try {
                Long id = Long.parseLong(issueIdField.getText().trim());
                IssuedBook ib = service.returnBook(id);
                String msg = String.format("Book returned successfully!\n'%s'\nFine: ₹%.2f",
                        ib.getBook().getTitle(), ib.getFineAmount());
                showSuccess(msg);
                issueIdField.setText(""); previewLabel.setText(" ");
                navigateTo("Return Book");
            } catch (NumberFormatException ex) {
                showError(page, "Issue ID must be a number.");
            } catch (Exception ex) {
                showError(page, ex.getMessage());
            }
        });

        // Overdue list
        List<IssuedBook> overdue = service.getOverdueBooks();
        String[] cols = {"ID", "Book", "Member", "Due Date", "Days Overdue", "Fine (₹)"};
        Object[][] data = new Object[overdue.size()][6];
        for (int i = 0; i < overdue.size(); i++) {
            IssuedBook ib = overdue.get(i);
            data[i] = new Object[]{ib.getId(), truncate(ib.getBook().getTitle(), 30),
                truncate(ib.getMember().getName(), 20), ib.getDueDate(),
                ib.getDaysOverdue(), String.format("%.2f", ib.calculateFine())};
        }

        JPanel tablePanel = buildCard("⚠ Overdue Books (" + overdue.size() + ")", buildStyledTable(cols, data));

        JPanel centerPanel = new JPanel(new BorderLayout(0, 20));
        centerPanel.setBackground(BG_MAIN);
        centerPanel.add(formCard, BorderLayout.NORTH);
        centerPanel.add(tablePanel, BorderLayout.CENTER);

        page.add(centerPanel, BorderLayout.CENTER);
        contentPanel.add(page, BorderLayout.CENTER);
    }

    // ═══════════════════════════════════════════════════════════════════════════
    //  REPORTS PAGE
    // ═══════════════════════════════════════════════════════════════════════════
    private void showReports() {
        JPanel page = new JPanel(new BorderLayout(0, 20));
        page.setBackground(BG_MAIN);

        JLabel title = new JLabel("Reports & Analytics");
        title.setFont(FONT_TITLE);
        title.setForeground(TEXT_DARK);
        page.add(title, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(2, 2, 16, 16));
        grid.setBackground(BG_MAIN);

        grid.add(buildReportCard("📚 All Books", service.getAllBooks().size() + " total books",
            buildBooksTable(service.getAllBooks(), new String[]{"ID","Title","Author","Available","Total"})));
        grid.add(buildReportCard("👥 All Members", service.getAllMembers().size() + " registered members",
            buildMembersTable(service.getAllMembers(), new String[]{"ID","Name","Email","Join Date","Status"})));

        List<IssuedBook> activeIssues = service.getAllActiveIssues();
        String[] issueCols = {"ID","Book","Member","Issue Date","Due Date","Status"};
        Object[][] issueData = new Object[activeIssues.size()][6];
        for (int i = 0; i < activeIssues.size(); i++) {
            IssuedBook ib = activeIssues.get(i);
            issueData[i] = new Object[]{ib.getId(), truncate(ib.getBook().getTitle(),28),
                truncate(ib.getMember().getName(),20), ib.getIssueDate(), ib.getDueDate(),
                ib.isOverdue() ? "⚠ Overdue" : "Active"};
        }
        grid.add(buildReportCard("📤 Active Issues", activeIssues.size() + " active", buildStyledTable(issueCols, issueData)));

        List<IssuedBook> all = service.getAllIssues();
        String[] allCols = {"ID","Book","Member","Issue Date","Return Date","Fine (₹)"};
        Object[][] allData = new Object[all.size()][6];
        for (int i = 0; i < all.size(); i++) {
            IssuedBook ib = all.get(i);
            allData[i] = new Object[]{ib.getId(), truncate(ib.getBook().getTitle(),28),
                truncate(ib.getMember().getName(),20), ib.getIssueDate(),
                ib.isReturned() ? ib.getReturnDate().toString() : "-",
                String.format("%.2f", ib.getFineAmount())};
        }
        grid.add(buildReportCard("📋 Full History", all.size() + " records", buildStyledTable(allCols, allData)));

        page.add(grid, BorderLayout.CENTER);
        contentPanel.add(page, BorderLayout.CENTER);
    }

    private JPanel buildReportCard(String title, String subtitle, JScrollPane table) {
        JPanel card = new JPanel(new BorderLayout(0, 8)) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(WHITE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
            }
        };
        card.setOpaque(false);
        card.setBorder(new EmptyBorder(14, 16, 14, 16));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(FONT_HEADER);
        titleLabel.setForeground(TEXT_DARK);

        JLabel subLabel = new JLabel(subtitle);
        subLabel.setFont(FONT_SMALL);
        subLabel.setForeground(TEXT_GRAY);

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.add(titleLabel, BorderLayout.NORTH);
        header.add(subLabel, BorderLayout.SOUTH);

        card.add(header, BorderLayout.NORTH);
        card.add(table, BorderLayout.CENTER);
        return card;
    }

    // ═══════════════════════════════════════════════════════════════════════════
    //  REUSABLE UI COMPONENTS
    // ═══════════════════════════════════════════════════════════════════════════
    private JScrollPane buildStyledTable(String[] cols, Object[][] data) {
        DefaultTableModel model = new DefaultTableModel(data, cols) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(model);
        table.setFont(FONT_LABEL);
        table.setForeground(TEXT_DARK);
        table.setBackground(WHITE);
        table.setRowHeight(36);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setSelectionBackground(new Color(240, 238, 255));
        table.setSelectionForeground(ACCENT_PURPLE);
        table.setBorder(BorderFactory.createEmptyBorder());

        JTableHeader header = table.getTableHeader();
        header.setFont(FONT_BOLD);
        header.setBackground(BG_MAIN);
        header.setForeground(TEXT_GRAY);
        header.setBorder(BorderFactory.createEmptyBorder());
        header.setPreferredSize(new Dimension(0, 36));
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(JLabel.LEFT);

        // Row stripe renderer
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object val, boolean sel, boolean foc, int row, int col) {
                Component c = super.getTableCellRendererComponent(t, val, sel, foc, row, col);
                if (!sel) c.setBackground(row % 2 == 0 ? WHITE : new Color(248, 248, 254));
                c.setForeground(TEXT_DARK);
                setBorder(new EmptyBorder(0, 12, 0, 8));
                if (val != null && val.toString().contains("⚠")) setForeground(ACCENT_PINK);
                if (val != null && val.toString().contains("✓")) setForeground(ACCENT_TEAL);
                return c;
            }
        });

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(WHITE);
        scroll.setBackground(WHITE);
        return scroll;
    }

    private JPanel buildCard(String title, Component content) {
        JPanel card = new JPanel(new BorderLayout(0, 10)) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(WHITE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
            }
        };
        card.setOpaque(false);
        card.setBorder(new EmptyBorder(14, 16, 14, 16));

        JPanel headerRow = new JPanel(new BorderLayout());
        headerRow.setOpaque(false);
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(FONT_HEADER);
        titleLabel.setForeground(TEXT_DARK);
        headerRow.add(titleLabel, BorderLayout.WEST);

        card.add(headerRow, BorderLayout.NORTH);
        card.add(content, BorderLayout.CENTER);
        return card;
    }

    private JButton buildPillButton(String text, Color fg, Color bg) {
        JButton btn = new JButton(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isRollover() ? bg.darker() : bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                super.paintComponent(g);
            }
        };
        btn.setForeground(fg);
        btn.setFont(FONT_BOLD);
        btn.setOpaque(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setBorder(new EmptyBorder(8, 18, 8, 18));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private JTextField buildFormField(String placeholder) {
        JTextField field = new JTextField() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(BG_MAIN);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                super.paintComponent(g);
            }
        };
        field.setFont(FONT_LABEL);
        field.setForeground(TEXT_DARK);
        field.setBackground(new Color(0, 0, 0, 0));
        field.setOpaque(false);
        field.setBorder(BorderFactory.createCompoundBorder(
            new RoundedBorder(10, new Color(220, 218, 248)),
            new EmptyBorder(8, 12, 8, 12)
        ));
        field.setPreferredSize(new Dimension(320, 38));
        return field;
    }

    private JTextField buildSearchField(String placeholder) {
        JTextField field = buildFormField(placeholder);
        field.setPreferredSize(new Dimension(300, 38));
        field.setForeground(TEXT_GRAY);
        field.setText(placeholder);
        field.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (field.getText().equals(placeholder)) { field.setText(""); field.setForeground(TEXT_DARK); }
            }
            public void focusLost(FocusEvent e) {
                if (field.getText().isEmpty()) { field.setText(placeholder); field.setForeground(TEXT_GRAY); }
            }
        });
        return field;
    }

    private JDialog buildDialog(String title, int w, int h) {
        JDialog dlg = new JDialog(this, title, true);
        dlg.setSize(w, h);
        dlg.setLocationRelativeTo(this);
        dlg.setBackground(WHITE);
        dlg.getContentPane().setBackground(WHITE);
        return dlg;
    }

    private Component hDivider() {
        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(235, 233, 252));
        sep.setMaximumSize(new Dimension(200, 1));
        JPanel wrap = new JPanel(new FlowLayout(FlowLayout.CENTER));
        wrap.setBackground(BG_SIDEBAR);
        wrap.setMaximumSize(new Dimension(220, 10));
        wrap.add(sep);
        return wrap;
    }

    private void showSuccess(String message) {
        JOptionPane.showMessageDialog(this, message, "Success ✓",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void showError(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private String truncate(String s, int max) {
        if (s == null) return "";
        return s.length() > max ? s.substring(0, max) + "…" : s;
    }

    // ─── Inner Border Classes ─────────────────────────────────────────────────
    static class RoundedBorder extends AbstractBorder {
        private final int radius;
        private final Color color;
        RoundedBorder(int r, Color c) { this.radius = r; this.color = c; }
        @Override public void paintBorder(Component c, Graphics g, int x, int y, int w, int h) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.drawRoundRect(x, y, w-1, h-1, radius, radius);
        }
        @Override public Insets getBorderInsets(Component c) { return new Insets(radius, radius, radius, radius); }
    }

    static class RoundBorderLabel extends AbstractBorder {
        @Override public void paintBorder(Component c, Graphics g, int x, int y, int w, int h) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(255, 200, 200));
            g2.drawRoundRect(x, y, w-1, h-1, 10, 10);
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════
    //  MAIN ENTRY POINT
    // ═══════════════════════════════════════════════════════════════════════════
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {}
            new LibraFlowApp();
        });
    }
}
