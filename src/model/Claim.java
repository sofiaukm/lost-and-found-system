
package model;

public class Claim {

    private User claimant;
    private Item item;
    private String proof;

    public Claim(User claimant, Item item, String proof) {
        this.claimant = claimant;
        this.item = item;
        this.proof = proof;
    }

    public User getClaimant() {
        return claimant;
    }

    public Item getItem() {
        return item;
    }

    public String getProof() {
        return proof;
    }
}
