package com.example.demo.bootstrap;

import com.example.demo.domain.InhousePart;
import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.InhousePartRepository;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.service.OutsourcedPartService;
import com.example.demo.service.OutsourcedPartServiceImpl;
import com.example.demo.service.ProductService;
import com.example.demo.service.ProductServiceImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 *
 *
 *
 *
 */
@Component
public class BootStrapData implements CommandLineRunner {

    private final PartRepository partRepository;
    private final ProductRepository productRepository;

    private final OutsourcedPartRepository outsourcedPartRepository;
    private final InhousePartRepository inhousePartRepository;

    public BootStrapData(PartRepository partRepository, ProductRepository productRepository, OutsourcedPartRepository outsourcedPartRepository, InhousePartRepository inhousePartRepository) {
        this.partRepository = partRepository;
        this.productRepository = productRepository;
        this.outsourcedPartRepository=outsourcedPartRepository;
        this.inhousePartRepository = inhousePartRepository;
    }

    @Override
    public void run(String... args) throws Exception {

       /*
        OutsourcedPart o= new OutsourcedPart();
        o.setCompanyName("Western Governors University");
        o.setName("out test");
        o.setInv(5);
        o.setPrice(20.0);
        o.setId(100L);
        outsourcedPartRepository.save(o);
        OutsourcedPart thePart=null;
        List<OutsourcedPart> outsourcedParts=(List<OutsourcedPart>) outsourcedPartRepository.findAll();
        for(OutsourcedPart part:outsourcedParts){
            if(part.getName().equals("out test"))thePart=part;
        }

        System.out.println(thePart.getCompanyName());
        */
        if (outsourcedPartRepository.count() == 0) {
            OutsourcedPart o1 = new OutsourcedPart();
            o1.setCompanyName("Apple");
            o1.setName("Smartphone Wide Angle Lens");
            o1.setInv(4);
            o1.setMinInv(1);
            o1.setMaxInv(60);
            o1.setPrice(130.00);
            o1.setId(135);
            outsourcedPartRepository.save(o1);
            OutsourcedPart thePart = null;
            List<OutsourcedPart> outsourcedParts = (List<OutsourcedPart>) outsourcedPartRepository.findAll();
            for (OutsourcedPart part : outsourcedParts) {
                if (part.getName().equals("Smartphone Wide Angle Lens")) thePart = part;
            }
            System.out.println(thePart.getCompanyName());

            OutsourcedPart o2 = new OutsourcedPart();
            o2.setCompanyName("Samsung");
            o2.setName("Screen Display");
            o2.setInv(5);
            o2.setMinInv(1);
            o2.setMaxInv(60);
            o2.setPrice(80.00);
            o2.setId(109);
            outsourcedPartRepository.save(o2);
            thePart = null;
            outsourcedParts = (List<OutsourcedPart>) outsourcedPartRepository.findAll();
            for (OutsourcedPart part : outsourcedParts) {
                if (part.getName().equals("Screen Display")) thePart = part;
            }
            System.out.println(thePart.getCompanyName());

            outsourcedParts = (List<OutsourcedPart>) outsourcedPartRepository.findAll();
            for (OutsourcedPart part : outsourcedParts) {
                System.out.println(part.getName() + " " + part.getCompanyName());
            }
        }

        if (inhousePartRepository.count() == 0) {
            InhousePart i1 = new InhousePart();
            i1.setName("Smartphone Battery");
            i1.setInv(9);
            i1.setMinInv(1);
            i1.setMaxInv(60);
            i1.setPrice(17.00);
            i1.setId(947);
            inhousePartRepository.save(i1);
            InhousePart thePart = null;
            List<InhousePart> inhouseParts = (List<InhousePart>) inhousePartRepository.findAll();
            for (InhousePart part : inhouseParts) {
                if (part.getName().equals("out test")) thePart = part;
            }

            InhousePart i2 = new InhousePart();
            i2.setName("Charging Port");
            i2.setInv(13);
            i2.setMinInv(1);
            i2.setMaxInv(60);
            i2.setPrice(30.00);
            i2.setId(582);
            inhousePartRepository.save(i2);
            thePart = null;
            inhouseParts = (List<InhousePart>) inhousePartRepository.findAll();
            for (InhousePart part : inhouseParts) {
                if (part.getName().equals("out test")) thePart = part;
            }

            InhousePart i3 = new InhousePart();
            i3.setName("SIM Card");
            i3.setInv(18);
            i3.setMinInv(1);
            i3.setMaxInv(60);
            i3.setPrice(45.00);
            i3.setId(473);
            inhousePartRepository.save(i3);
            thePart = null;
            inhouseParts = (List<InhousePart>) inhousePartRepository.findAll();
            for (InhousePart part : inhouseParts) {
                if (part.getName().equals("out test")) thePart = part;
            }
        }

        /*
        Product bicycle= new Product("bicycle",100.0,15);
        Product unicycle= new Product("unicycle",100.0,15);
        productRepository.save(bicycle);
        productRepository.save(unicycle);
        */
        if (productRepository.count() == 0) {
            Product Apple_iPhone= new Product("Apple iPhone",550.00,15);
            Product Samsung= new Product("Samsung",600.00,19);
            Product Motorola= new Product("Motorola",300.00,13);
            Product Asus= new Product("Asus",299.99,12);
            Product OnePlus= new Product("OnePlus",400.00,17);
            productRepository.save(Apple_iPhone);
            productRepository.save(Samsung);
            productRepository.save(Motorola);
            productRepository.save(Asus);
            productRepository.save(OnePlus);
        }

        System.out.println("Started in Bootstrap");
        System.out.println("Number of Products"+productRepository.count());
        System.out.println(productRepository.findAll());
        System.out.println("Number of Parts"+partRepository.count());
        System.out.println(partRepository.findAll());

    }
}
