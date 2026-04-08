import javax.persistence.*;
import java.util.List;

@Entity
public class Asset {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long assetId;

    @Column
    private String assetName;

    @Column
    private String assetType;

    @Column
    private double marketPrice;

    @OneToMany(mappedBy = "asset")
    private List<Holding> holdings;

    @OneToMany(mappedBy = "asset")
    private List<Transaction> transactions;

    public Asset(Long assetId, String assetName, String assetType, double marketPrice, List<Holding> holdings, List<Transaction> transactions) {
        this.assetId = assetId;
        this.assetName = assetName;
        this.assetType = assetType;
        this.marketPrice = marketPrice;
        this.holdings = holdings;
        this.transactions = transactions;
    }

    public Long getAssetId() { return assetId; }

    public String getAssetName() { return assetName; }
    public void setAssetName(String assetName) { this.assetName = assetName; }

    public String getAssetType() { return assetType; }
    public void setAssetType(String assetType) { this.assetType = assetType; }

    public double getMarketPrice() { return marketPrice; }
    public void setMarketPrice(double marketPrice) { this.marketPrice = marketPrice; }

    public List<Holding> getHoldings() { return holdings; }
    public void setHoldings(List<Holding> holdings) { this.holdings = holdings; }

    public List<Transaction> getTransactions() { return transactions; }
    public void setTransactions(List<Transaction> transactions) { this.transactions = transactions; }
}
