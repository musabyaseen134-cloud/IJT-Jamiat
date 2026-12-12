package com.ijtjamiat.client;

import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class IjtMenuScreen extends Screen {
    private static final String[] TITLES = {
        "Raat Ka Aakhri Scroll", "Pehla Qadam", "Dosti, Mazaaq aur Pehla Imtihan",
        "Pehli Zimmedari", "Toota Hua Bharosa", "Jab Abbu Beemar Huay",
        "Nafs Ka Imtihan", "College Ka Pehla Din", "Rafiq Ka Safar",
        "Umeedwar-e-Rukniyat", "Goshwara Ka Safar", "Ahd-e-Rukniyat",
        "Pehli Nazamat", "Shehar Se Soobay Tak", "Sailaab Aur Khidmat",
        "Soobai Zimmedari Ka Aaghaz", "Shura Aur Faislay", "Sab Se Bari Nakaami",
        "Ego Ka Akhri Imtihan", "Graduation Aur Alvida College", "Nazim-e-Sooba",
        "Markazi Safar", "Woh Naam Jo Fiza Mein Goonjne Laga", "Intikhab Ki Raat",
        "Nazim-e-Aala"
    };

    private static final String[] STORY = {
        "December ki sard raat. Hamza reels scroll kar raha hai, jab kal ka maths test uska intezar kar raha hai. Ammi usay yaad dilati hain ke roz thora waqt apni taleem aur apni roohani zindagi ke liye bhi nikalo. Hamza phone side par rakhta hai, maths revise karta hai aur Quran ka aik safha parhta hai. Uska safar kisi bade elan se nahi, aik chhote faislay se shuru hota hai.",
        "Fajr ke baad Hamza school jata hai. Maths test mein usay apni mehnat ka faida nazar aata hai. Lunch break mein uski mulaqat Zain se hoti hai, jo usay Bazm ke school programme mein bulata hai. Hamza naye mahaul se hichkichata hai, magar quiz mein ghalat jawab dene ke bawajood uski himmat barhai jati hai.",
        "Hamza aur Zain library saaf karne ke project mein team sambhalte hain. Kuch classmates mazaak urate hain, lekin Hamza kaam ki qeemat samajhne lagta hai. Phir Bilal usay maths paper hasil karne ka mauqa deta hai. Hamza imandari ka faisla karta hai aur cheating se inkar kar deta hai.",
        "Result day par Hamza maths mein 82 percent leta hai. Uski mehnat rang lati hai. Bazm ke Nazim Bhai usay camp ki registration aur attendance ki zimmedari dete hain. Hamza pehli dafa samajhta hai ke bharosa milna khushi bhi hai aur amanat bhi.",
        "Ek ghalat fehmi aur ilzam Hamza ko pareshan kar dete hain. Woh foran jawab dena chahta hai, magar saboot samajhne aur baat sunne ka waqt leta hai. Usay pata chalta hai ke har baat ka jawab gusse se nahi diya jata; sachai aur sabr se rishtay sambhalte hain.",
        "School ke darmiyan Ammi ka phone aata hai: Abbu hospital mein hain. Hamza ki duniya badal jati hai. Woh ghar walon ke saath khara hota hai, apni parhai aur zimmedariyon ko naye andaaz se balance karta hai. Abbu ki sehat behtar hoti hai aur Hamza ko family ki ahmiyat gehrai se samajh aati hai.",
        "Do saal baad Hamza school convention ki management team lead karta hai. Tareef aur izzat uske andar ego paida karne lagti hai. Jab event mein kami reh jati hai, usay apni ghalti aur team ki qeemat samajh aati hai. Woh seekhta hai ke leader banna, leader nazar aane se mukhtalif hai.",
        "Hamza college ke pehle din naye campus, naye classmates aur naye routine se rubaru hota hai. Woh Saad se milta hai aur dheere dheere apni jagah banata hai. Purani aadatein aur naye goals ke darmiyan usay tawazun seekhna hota hai.",
        "College mein study circles aur dosti ka silsila barhta hai. Usman Bhai usay samjhate hain ke sirf attendance nahi, ilm ko samajhna aur doosron ke kaam aana bhi zaroori hai. Hamza aik fellow student ki pareshani sunta aur uski madad ka rasta dhoondta hai.",
        "Usman Bhai Hamza se poochte hain ke kya woh Rafiq banna chahta hai. Hamza jaldi jawab nahi deta. Woh apne ghar, taleem aur niyyat par ghour karta hai. Aakhir woh zimmedari qabool karne ka faisla karta hai aur naye students se rabta, study circles aur academic madad mein hissa leta hai.",
        "Rukniyat ke bare mein seekhne ke baad Hamza goshwara bharne ke faislay par ghour karta hai. Woh apni kamzoriyon ko dekhta hai aur samajhta hai ke ye koi award nahi, balkay zyada zimmedari ka marhala hai. Woh jaldbazi ke bajaye samajh kar faisla karta hai.",
        "Hamza ahd-e-rukniyat ke program mein shirkat karta hai. Ye lamha uske liye show ya taaliyon ka nahi, apni niyyat aur zimmedari ko samajhne ka hai. Ahd ke baad woh mehsoos karta hai ke safar khatam nahi hua; ab khidmat ka naya marhala shuru hai.",
        "Kuch mahine baad Hamza ko unit ki zimmedari di jati hai. Woh khush bhi hota hai aur fikarmand bhi. Meetings, planning, reports aur team ke masail uske samne aate hain. Woh seekhta hai ke zimmedari ka matlab sab ki baat sunna aur khud misaal banna hai.",
        "Hamza ko soobai satah ki tarbiyati nashist mein bulaya jata hai. Mukhtalif shehron ke log apne tajurbe aur masail share karte hain. Hamza ko ehsaas hota hai ke uske shehar ki kahani poori tasveer ka sirf aik hissa hai.",
        "Sailaab ki khabron ke baad team relief centre mein ration, kapray, blankets aur zaroori samaan sort karti hai. Hamza team ko safe aur munazzam tareeqay se kaam karne mein madad deta hai. Woh samajhta hai ke khidmat sirf alfaaz nahi, logon ki mushkil mein unka saath dena hai.",
        "Relief mission ke baad Hamza ko soobai team ka hissa banne ki dawat milti hai. Woh apni purani ghaltiyan, team ki madad aur seekhay huay sabak yaad karta hai. Ab uska sawal ye nahi ke maqam kya milega, balkay ye hai ke amanat ka haq kaise ada hoga.",
        "Shura mein mukhtalif rai samne aati hain. Hamza pehle apni baat par zor dena chahta hai, phir doosron ko sunta hai. Mashwara, daleel aur insaf ke zariye team aik behtar faislay tak pohanchti hai.",
        "Aik bara program umeed ke mutabiq kamyab nahi hota. Hamza ko lagta hai ke uski mehnat zaya ho gayi. Usman Bhai usay samjhate hain ke nakaami se seekhna bhi safar ka hissa hai. Hamza zimmedari qabool karta aur dobara behtar planning ka irada karta hai.",
        "Hamza ko apne ego ka aik aur imtihan dena hota hai. Woh samajhta hai ke tareef aur tanqeed dono aarzi hain. Woh maafi qabool karta, doosron ko credit deta aur apni rai ko aakhri sach samajhna chhor deta hai.",
        "Graduation ka waqt aa jata hai. College ki yaadein, dost aur study circles uske zehan mein ghoomte hain. Hamza alvida ke saath naye safar ke liye tayyar hota hai aur diary mein un logon ka shukriya likhta hai jinhon ne uski rehnumai ki.",
        "Hamza ko Nazim-e-Sooba ki story responsibility milti hai. Woh mukhtalif ilaqon ki teams, reports aur zarooriyat ko samajhne ki koshish karta hai. Usay pata chalta hai ke har naya marhala zyada logon ki zimmedari aur zyada tawazu mangta hai.",
        "Markazi safar mein Hamza Pakistan ke mukhtalif ilaqon ke saathiyon se milta hai. Punjab, Sindh, Khyber Pakhtunkhwa, Balochistan, AJK aur Gilgit-Baltistan ke tajurbe sun kar uski soch wasi hoti hai. Woh seekhta hai ke har ilaqay ki zarooriyat ko samajhna zaroori hai.",
        "Hamza ka naam bari zimmedari ke liye socha jane lagta hai. Woh intezar ke dino mein apni diary likhta hai aur apne safar ko yaad karta hai. Usay samajh aata hai ke asal qeemat kisi naam ya ohday mein nahi, niyyat aur khidmat mein hai.",
        "Intikhab ki raat Hamza ke liye bechaini aur sukoon dono laati hai. Woh kisi maqam ki zid nahi karta. Woh dua karta hai ke jo amanat uske liye behtar ho, usay uska haq ada karne ki taufeeq mile.",
        "Markazi hall mein nateeja sunaya jata hai. Hamza Ahmed ka naam pukara jata hai. Woh Nazim-e-Aala ki story responsibility qabool karta hai, magar usay yaad rehta hai ke ye fakhr ka nahi, amanat ka lamha hai. Safar ka sab se bara sabaq: maqam se zyada khidmat aur tawazu aham hain."
    };

    private static final String[] TASKS = {
        "Phone ko side par rakho, maths ki kitab kholo aur apne pehle study session ka irada karo.",
        "School programme mein jao, Zain se milo aur quiz mein hissa lo.",
        "Library ko saaf aur munazzam karo; imandari ke imtihan mein sahi faisla karo.",
        "Camp registration aur attendance ko durust tareeqay se arrange karo.",
        "Ghalat fehmi ko suljhane ke liye dono taraf ki baat suno aur sach check karo.",
        "Ghar walon ka saath do aur parhai ke saath ghar ki zimmedari balance karo.",
        "Convention ki kami ka jaiza lo aur team ko credit do.",
        "College campus explore karo aur naye classmates se taaruf karo.",
        "Study circle attend karo aur aik student ki taleemi madad karo.",
        "Apni niyyat par ghour karo aur Rafiq ki zimmedari samajh kar faisla lo.",
        "Goshwara ke safar mein apni tayari aur zimmedariyon ka jaiza lo.",
        "Ahd ke maani samjho aur apni diary mein aik reflection likho.",
        "Unit team ke liye aik fair weekly plan tayyar karo.",
        "Mukhtalif shehron ki zarooriyat aur reports samjho.",
        "Relief centre mein supplies sort karo; unsafe ilaqon mein na jao.",
        "Soobai team ke liye aik accountable plan banao.",
        "Sab ki rai sun kar mashwaray se faisla karo.",
        "Nakaami ka jaiza lo, apni ghalti tasleem karo aur plan behtar banao.",
        "Apne ego par qaboo pao aur doosron ki mehnat ko tasleem karo.",
        "College ko alvida kaho aur apne safar ki diary mukammal karo.",
        "Soobai level par mukhtalif teams ki zarooriyat samjho.",
        "Mukhtalif ilaqon ke tajurbe suno aur unka muqabla samajh se karo.",
        "Apni niyyat aur safar par khamoshi se ghour karo.",
        "Intikhab ke nateeje ko sabr aur izzat se qabool karne ke liye tayyar ho.",
        "Aakhri diary reflection likho: maqam se zyada amanat aur khidmat."
    };

    private final String npc;
    private int chapter;

    public IjtMenuScreen() { this(null); }

    public IjtMenuScreen(String npc) {
        super(Component.literal("IJT Jamiat - Hamza Ka Safar"));
        this.npc = npc;
        this.chapter = 0;
    }

    @Override
    protected void init() {
        this.chapter = loadProgress();
        int x = this.width / 2 - 110;
        int y = this.height - 54;
        if (chapter > 0) {
            addRenderableWidget(Button.builder(Component.literal("Previous Chapter"), b -> {
                chapter = Math.max(0, chapter - 1);
                saveProgress(chapter);
                refresh();
            }).bounds(x - 5, y, 105, 20).build());
        }
        String buttonText = chapter >= TITLES.length - 1 ? "Finish Story" : "Continue Story";
        addRenderableWidget(Button.builder(Component.literal(buttonText), b -> {
            if (chapter < TITLES.length - 1) chapter++;
            else chapter = TITLES.length;
            saveProgress(chapter);
            refresh();
        }).bounds(x + 105, y, 110, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Close"), b -> onClose())
            .bounds(this.width / 2 - 35, y + 25, 70, 20).build());
    }

    private void refresh() {
        if (this.minecraft != null) this.minecraft.setScreen(new IjtMenuScreen(npc));
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
        super.extractRenderState(graphics, mouseX, mouseY, delta);
        int center = this.width / 2;
        int top = 34;
        graphics.fill(center - 175, 18, center + 175, this.height - 18, 0xE8101B18);
        graphics.fill(center - 175, 18, center + 175, 21, 0xFF2D8B61);
        graphics.text(this.font, "IJT JAMIAT  |  HAMZA KA SAFAR", center - 120, top, 0xFFFFFFFF, true);

        if (npc != null) {
            graphics.text(this.font, npc + " speaks:", center - 155, top + 25, 0xFF9AD6B4, true);
        }
        if (chapter >= TITLES.length) {
            graphics.text(this.font, "THE JOURNEY CONTINUES", center - 90, top + 58, 0xFFFFD76A, true);
            drawWrapped(graphics, "Hamza ne seekha ke asal kamyabi ohday mein nahi, balkeh amanat, ikhlas, khidmat aur tawazu mein hai. Shukriya is safar ka hissa banne ke liye.", center - 155, top + 88, 310, 0xFFFFFFFF, 11);
        } else {
            graphics.text(this.font, "CHAPTER " + (chapter + 1) + " / 25", center - 155, top + 25, 0xFFFFD76A, true);
            graphics.text(this.font, TITLES[chapter], center - 155, top + 45, 0xFF9AD6B4, true);
            drawWrapped(graphics, STORY[chapter], center - 155, top + 72, 310, 0xFFFFFFFF, 11);
            graphics.text(this.font, "STORY TASK", center - 155, this.height - 112, 0xFFFFD76A, true);
            drawWrapped(graphics, TASKS[chapter], center - 155, this.height - 96, 310, 0xFFFFFFFF, 10);
        }
        graphics.text(this.font, "Progress is saved separately for this single-player world.", center - 145, this.height - 27, 0xFFB6C6BE, true);
    }

    private void drawWrapped(GuiGraphicsExtractor graphics, String text, int x, int y, int maxWidth, int color, int lineHeight) {
        StringBuilder line = new StringBuilder();
        for (String word : text.split(" ")) {
            String candidate = line.length() == 0 ? word : line + " " + word;
            if (this.font.width(candidate) > maxWidth && line.length() > 0) {
                graphics.text(this.font, line.toString(), x, y, color, false);
                y += lineHeight;
                line = new StringBuilder(word);
            } else {
                line = new StringBuilder(candidate);
            }
        }
        if (line.length() > 0) graphics.text(this.font, line.toString(), x, y, color, false);
    }

    private int loadProgress() {
        Properties p = readProperties();
        return Math.max(0, Math.min(TITLES.length, Integer.parseInt(p.getProperty(worldKey(), "0"))));
    }

    private void saveProgress(int value) {
        Properties p = readProperties();
        p.setProperty(worldKey(), Integer.toString(value));
        try {
            Path file = savePath();
            Files.createDirectories(file.getParent());
            try (OutputStream out = Files.newOutputStream(file)) { p.store(out, "IJT Jamiat single-player story progress"); }
        } catch (Exception ignored) { }
    }

    private Properties readProperties() {
        Properties p = new Properties();
        try {
            Path file = savePath();
            if (Files.exists(file)) try (InputStream in = Files.newInputStream(file)) { p.load(in); }
        } catch (Exception ignored) { }
        return p;
    }

    private Path savePath() {
        return Minecraft.getInstance().gameDirectory.toPath().resolve("config/ijt_jamiat_story.properties");
    }

    private String worldKey() {
        if (this.minecraft != null && this.minecraft.getSingleplayerServer() != null) {
            return "world." + this.minecraft.getSingleplayerServer().getWorldData().getLevelName().replaceAll("[^A-Za-z0-9._-]", "_");
        }
        return "world.singleplayer";
    }
}
