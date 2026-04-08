import javax.persistence.*;
import java.util.List;

@Entity
public class Portfolio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long portfolioId;

    @Column
    private String portfolioName;

    @Column
    private double totalValue;

    @Column
    private String createdDate;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    @OneToMany(mappedBy = "portfolio")
    private List<Holding> holdings;

    @OneToMany(mappedBy = "portfolio")
    private List<Transaction> transactions;

    public Portfolio(Long portfolioId, String portfolioName, double totalValue, String createdDate, Client client, List<Holding> holdings, List<Transaction> transactions) {
        this.portfolioId = portfolioId;
        this.portfolioName = portfolioName;
        this.totalValue = totalValue;
        this.createdDate = createdDate;
        this.client = client;
        this.holdings = holdings;
        this.transactions = transactions;
    }

    public Long getPortfolioId() { return portfolioId; }

    public String getPortfolioName() { return portfolioName; }
    public void setPortfolioName(String portfolioName) { this.portfolioName = portfolioName; }

    public double getTotalValue() { return totalValue; }
    public void setTotalValue(double totalValue) { this.totalValue = totalValue; }

    public String getCreatedDate() { return createdDate; }
    public void setCreatedDate(String createdDate) { this.createdDate = createdDate; }

    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }

    public List<Holding> getHoldings() { return holdings; }
    public void setHoldings(List<Holding> holdings) { this.holdings = holdings; }

    public List<Transaction> getTransactions() { return transactions; }
    public void setTransactions(List<Transaction> transactions) { this.transactions = transactions; }
}
