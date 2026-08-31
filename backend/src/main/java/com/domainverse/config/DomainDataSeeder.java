package com.domainverse.config;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class DomainDataSeeder {
    private static final Logger log = LoggerFactory.getLogger(DomainDataSeeder.class);
    public void seedFinTech() { log.debug("FinTech seed"); }
    public void seedHealthcare() { log.debug("Healthcare seed"); }
    public void seedCybersecurity() { log.debug("Cybersecurity seed"); }
    public void seedNetworking() { log.debug("Networking seed"); }
    public void seedLogistics() { log.debug("Logistics seed"); }
    public void seedEducation() { log.debug("Education seed"); }
    public void seedAgriculture() { log.debug("Agriculture seed"); }
    public void seedLegal() { log.debug("Legal seed"); }
    public void seedInsurance() { log.debug("Insurance seed"); }
    public void seedPropTech() { log.debug("PropTech seed"); }
    public void seedEmbedded() { log.debug("Embedded seed"); }
    public void seedAll() {
        seedFinTech(); seedHealthcare(); seedCybersecurity(); seedNetworking();
        seedLogistics(); seedEducation(); seedAgriculture(); seedLegal();
        seedInsurance(); seedPropTech(); seedEmbedded();
        log.info("Domain seeds executed");
    }
}
