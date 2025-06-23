package etf.ri.rma.newsfeedapp.data

import etf.ri.rma.newsfeedapp.model.NewsItem
import etf.ri.rma.newsfeedapp.model.NewsEntity
import etf.ri.rma.newsfeedapp.model.TagsEntity

object NewsData {
    fun getAllNews(): List<NewsItem> = listOf(
        // valja
        NewsItem(
            newsEntity = NewsEntity(
                id = 1,
                uuid = "9cacce39-0859-4054-9879-077464f3c21a",
                title = "Ukrainian army units compete for weapons; start-ups compete for their business",
                snippet = "Fast-paced, iterative, gritty and incredibly successful innovation is sustaining Ukraine's defence against its adversaries.",
                imageUrl = "https://www.themandarin.com.au/wp-content/uploads/sites/5/2025/05/Ukraine.jpg?quality=70&w=1024",
                category = "politics",
                isFeatured = false,
                source = "themandarin.com.au",
                publishedDate = "26-05-2025"
            ),
            tags = listOf("television camera", "television equipment", "car", "electronic equipment", "transportation", "cockpit", "equipment", "vehicle", "seat", "engine", "automobile", "short circuit", "auto", "motor", "device", "motorcycle", "man", "support", "machine", "metal", "people", "power", "speed", "male", "transport", "driver", "industry", "adult", "technology", "hood", "automotive", "mechanic", "sport", "person", "repair", "drive", "bike", "black", "diesel", "wheel", "work", "road", "mechanical", "steel", "fuel", "expensive", "uniform", "weapon", "metallic", "safety", "mask", "color", "modern", "new", "sexy", "race", "chrome", "fast", "professional", "part", "attractive", "biker", "job", "interior", "tool", "soldier", "sidecar", "military", "helmet", "model", "service", "sports", "entertainment", "occupation", "digital", "active", "light", "shiny", "chopper", "motorbike", "garage", "camouflage", "racing", "ride", "powerful", "driving", "gas", "war", "microphone", "protection", "lifestyle", "working", "travel").mapIndexed { index, tag ->
                TagsEntity(id = index + 1, value = tag)
            }
        ),

        NewsItem(
            newsEntity = NewsEntity(
                id = 2,
                uuid = "a8da5087-4363-4823-a6d7-0ad18d9ea222",
                title = "Trump pardons Virginia sheriff convicted of federal bribery charges",
                snippet = "Scott Jenkins, who was sheriff in Culpeper, was to report to jail on Tuesday.",
                imageUrl = "https://i.abcnewsfe.com/a/a5dcc3a1-3d12-498f-ad1a-15ff75713e82/jenkins-gty-er-250526_1748290878383_hpMain_16x9.jpg?w=1600",
                category = "politics",
                isFeatured = false,
                source = "abcnews.go.com",
                publishedDate = "26-05-2025"
            ),
            tags = listOf("businessman", "man", "executive", "male", "suit", "person", "business", "handsome", "speaker", "secretary", "professional", "tie", "portrait", "corporate", "articulator", "manager", "entrepreneur", "confident", "office", "adult", "people", "senior", "mature", "communicator", "face", "success", "looking", "work", "smile", "businesspeople", "expression", "successful", "modern", "baron", "friendly", "boss", "happy", "men", "smiling", "black", "job", "phone", "old", "elderly", "serious", "lifestyle", "alone", "communication", "shirt", "one", "occupation", "indoor", "casual", "formal", "glasses", "call", "older", "mobile", "standing", "sitting", "businessperson", "leader", "jacket", "confidence", "only", "cheerful", "career", "attractive", "gray hair", "40s", "cellphone", "worker", "hand", "1", "working", "cell", "talking", "computer", "guy", "smart", "hair", "studio", "cellular", "indoors", "look", "leadership", "thinking", "desk", "telephone", "happiness", "gray", "director", "employee", "meeting", "good", "performer", "human", "stylish", "employment", "laugh", "age", "head", "one person", "cutout", "room").mapIndexed { index, tag ->
                TagsEntity(id = index + 100, value = tag)
            }
        ),

        NewsItem(
            newsEntity = NewsEntity(
                id = 3,
                uuid = "b1c32c14-085b-41b8-b445-e2248877b169",
                title = "Will Zalatoris undergoes surgery for herniated disks",
                snippet = "Will Zalatoris will miss the rest of the FedEx Cup season after undergoing another back surgery.",
                imageUrl = "https://a.espncdn.com/combiner/i?img=%2Fphoto%2F2024%2F0306%2Fr1300621_1296x729_16%2D9.jpg",
                category = "sports",
                isFeatured = false,
                source = "espn.com",
                publishedDate = "26-05-2025"
            ),
            tags = listOf("ballplayer", "player", "athlete", "person", "man", "contestant", "male", "people", "happy", "sport", "adult", "hat", "outdoors", "portrait", "outdoor", "iron", "smiling", "lifestyle", "helmet", "active", "leisure", "park", "one", "ball", "outside", "summer", "happiness", "worker", "smile", "handsome", "senior", "work", "guy", "countryside", "playing", "exercise", "baseball", "grass", "fun", "healthy", "recreation", "child", "job", "boy", "construction", "safety", "equipment", "contractor", "clothing", "professional", "cute", "activity", "uniform", "face", "hobby", "standing", "builder", "day", "foreman", "tree", "childhood", "hardhat", "pretty", "sports equipment", "cheerful", "health", "little", "hiking", "forest", "hard", "play", "men", "baseball equipment", "attractive", "game", "looking", "backpack", "engineer", "golfer", "shirt", "youth", "field", "joy", "occupation", "kid", "game equipment", "inspector", "hiker", "spring", "sitting", "athletic", "golf", "casual", "walk", "build", "relax", "manager", "action", "sports", "fit", "competition", "20s", "business", "success").mapIndexed { index, tag ->
                TagsEntity(id = index + 200, value = tag)
            }
        ),

        NewsItem(
            newsEntity = NewsEntity(
                id = 4,
                uuid = "595629e8-d2c8-4c02-9f8b-4646f7ecc66d",
                title = "Wells Fargo's asset cap is finally gone. It's the news investors have been waiting for",
                snippet = "A key catalyst for Wells Fargo stock is finally here. The Federal Reserve Board announced Tuesday that it is finally lifting the $1.95 trillion asset cap impose...",
                imageUrl = "https://image.cnbcfm.com/api/v1/image/108151935-1748531531736-gettyimages-2217665275-mms26574_5ytkay7j.jpeg?v=1748531594&w=1920&h=1080",
                category = "business",
                isFeatured = false,
                source = "cnbc.com",
                publishedDate = "03-06-2025"
            ),
            tags = listOf("executive", "businessman", "man", "business", "suit", "male", "person", "corporate", "office", "handsome", "professional", "people", "portrait", "baron", "men", "tie", "senior", "manager", "confident", "businesspeople", "secretary", "mature", "adult", "work", "happy", "success", "team", "smiling", "boss", "successful", "looking", "teamwork", "job", "elderly", "smart", "colleagues", "working", "old", "meeting", "communication", "smile", "standing", "modern", "partners", "formal", "black", "glasses", "face", "businessmen", "businesswoman", "corporation", "group", "worker", "friendly", "older", "computer", "desk", "speaker", "company", "sitting", "occupation", "laptop", "serious", "expression", "40s", "partnership", "together", "entrepreneur", "career", "planner", "articulator", "lifestyle", "hand", "staff", "thinking", "hands", "building", "studio", "cheerful", "workers", "leadership", "confidence", "workplace", "contemporary", "shirt", "one", "gray hair", "businessperson", "busy", "happiness", "two", "good", "positive", "human", "communicator", "indoor", "indoors", "couple", "agreement", "cooperation", "partner", "leader", "attractive", "collar", "adults", "commerce", "environment").mapIndexed { index, tag ->
                TagsEntity(id = index + 300, value = tag)
            }
        ),

        NewsItem(
            newsEntity = NewsEntity(
                id = 5,
                uuid = "845d439e-e66f-4523-b9e9-4e6276145776",
                title = "The Last of Us Season 2 Cliffhanger: Questions Fans Need Answered",
                snippet = "The Last of Us season 2 finale left viewers with some lingering questions ahead of the show's forthcoming third season.",
                imageUrl = "https://www.usmagazine.com/wp-content/uploads/2025/05/bella-ramsey_15-THe-Last-of-Us-Burning-Questions.jpg?crop=0px,68px,2000px,1051px&resize=1200,630&quality=86&strip=all",
                category = "entertainment",
                isFeatured = false,
                source = "usmagazine.com",
                publishedDate = "26-05-2025"
            ),
            tags = listOf("suit", "man", "male", "person", "adult", "people", "business", "portrait", "office", "businessman", "clothing", "handsome", "attractive", "professional", "smiling", "casual", "jacket", "standing", "work", "face", "garment", "fashion", "couple", "happy", "black", "smile", "executive", "one", "looking", "boy", "room", "men", "lifestyle", "speaker", "shirt", "guy", "corporate", "home", "dress", "style", "wall", "indoors", "tie", "human", "love", "confident", "family", "cheerful", "senior", "articulator", "happiness", "model", "alone", "holding", "worker", "modern", "together", "sexy", "husband", "serious", "expression", "clothes", "child", "occupation", "pretty", "success", "job", "interior", "working", "covering", "jeans", "sitting", "elegant", "communicator", "fashionable", "manager", "hand", "device", "single", "indoor", "stylish", "lady", "elevator", "to", "entrepreneur", "consumer goods", "wife", "dark", "relationship", "trendy", "life", "businesswoman", "color", "kid", "day", "teacher", "look").mapIndexed { index, tag ->
                TagsEntity(id = index + 400, value = tag)
            }
        ),

        NewsItem(
            newsEntity = NewsEntity(
                id = 6,
                uuid = "e6f6bc89-d078-4e9e-a3fc-a4b795561eaa",
                title = "Scientists Develop Protein Coating That Blocks All Bacteria",
                snippet = "Researchers have managed to make a surface coating that mimics \"resilin,\" a protein found in insects. The coating has demonstrated an astonishing ability to...",
                imageUrl = "https://www.techjuice.pk/wp-content/uploads/2025/05/experts-warn-of-deadly-super-typhoid-spread-techjuice-177400.jpg",
                category = "tech",
                isFeatured = false,
                source = "techjuice.pk",
                publishedDate = "03-06-2025"
            ),
            tags = listOf("herb", "vascular plant", "vegetable", "plant", "pink", "light", "color", "weed", "glow", "art", "flower", "night", "backgrounds", "fractal", "design", "digital", "fireworks", "texture", "colorful", "bright", "space", "celebration", "black", "lines", "modern", "firework", "flame", "pattern", "dandelion", "party", "futuristic", "holiday", "shiny", "shapes", "backdrop", "glowing", "wallpaper", "star", "colors", "fire", "artistic", "graphics", "sky", "celebrate", "festival", "geometric", "display", "year", "spring", "abstracts", "explosion", "circles", "curves", "yellow", "fun", "graphic", "purple", "independence", "flora", "material", "new", "shape", "textures", "style", "stars", "motion", "event", "dark", "organism", "fractals", "decoration", "drawings", "cubes", "sparkle", "wave", "dynamic", "bloom", "botany", "energy", "festive", "close", "gradients", "textured", "designs", "mist", "round", "illuminated", "unique", "3d", "seed", "field", "summer", "lights", "effect", "fantasy", "fly", "shrub", "grass", "vibrant", "explode", "blurs", "swirls", "ripples", "fog", "flash", "orange", "amaranth", "patterns", "happy", "closeup", "generated", "blossom", "soft", "woody plant", "concepts", "day").mapIndexed { index, tag ->
                TagsEntity(id = index + 500, value = tag)
            }
        ),

        NewsItem(
            newsEntity = NewsEntity(
                id = 7,
                uuid = "df4ad427-a672-4c67-b6c6-6f81aa00e164",
                title = "Tesla stock jumps after announcement it will join S&P 500 in one go",
                snippet = "Tesla's stock price surged early Tuesday after the company announced major expansion plans.",
                imageUrl = "https://nypost.com/wp-content/uploads/sites/2/2020/12/tesla-52.jpg?quality=90&strip=all&w=1200",
                category = "business",
                isFeatured = false,
                source = "nypost.com",
                publishedDate = "25-05-2025"
            ),
            tags = listOf("architecture", "building", "office", "elevator", "urban", "city", "structure", "device", "modern", "window", "lifting device", "house", "interior", "center", "glass", "facade", "business", "sky", "light", "warehouse", "construction", "locker", "apartment", "wall", "windows", "residential", "fastener", "exterior", "inside", "metal", "home", "concrete", "estate", "reflection", "high", "roof", "design", "industry", "steel", "travel", "hall", "restraint", "buildings", "furniture", "corporate", "3d", "industrial", "station", "new", "mirror", "living", "perspective", "floor", "street", "door", "landmark", "balcony", "work", "room", "block", "space", "tall", "commercial", "wood", "tourism", "historic", "decor", "indoors", "floors", "mansion", "stairs", "housing", "district", "property", "luxury", "build", "gate", "people", "futuristic", "transportation", "bright").mapIndexed { index, tag ->
                TagsEntity(id = index + 600, value = tag)
            }
        ),

        NewsItem(
            newsEntity = NewsEntity(
                id = 8,
                uuid = "6aa4fe37-074f-436a-b552-91161819d3d2",
                title = "Gigi and Bella Hadid's Dad Mohamed Hadid: His Life and Career",
                snippet = "Mohamed Hadid is best known as dad to daughters Gigi and Bella Hadid — but he's also made a name for himself in the real estate industry.\n\nMohamed was born ...",
                imageUrl = "https://www.usmagazine.com/wp-content/uploads/2025/05/GettyImages-2215504166-What-to-Know-About-Mohamed-Hadid.jpg?crop=0px,96px,1331px,699px&resize=1200,630&quality=86&strip=all",
                category = "entertainment",
                isFeatured = false,
                source = "usmagazine.com",
                publishedDate = "30-05-2025"
            ),
            tags = listOf("suit", "garment", "clothing", "businessman", "consumer goods", "covering", "man", "business", "male", "executive", "handsome", "corporate", "person", "adult", "confident", "success", "office", "professional", "people", "boss", "commodity", "successful", "standing", "expression", "portrait", "happy", "tie", "work", "looking", "manager", "worker", "job", "smiling", "businesswoman", "elegant", "one", "face", "company", "smile", "formal", "businesspeople", "guy", "men", "attractive", "modern", "jacket", "smart", "confidence", "hand", "casual", "entrepreneur", "shirt", "black", "lifestyle", "friendly", "alone", "businessperson", "team", "cheerful", "studio", "human", "20s", "model", "holding", "serious", "mature", "building", "trench coat", "corporation", "working", "fashion", "coat", "teamwork", "occupation", "colleagues", "collar", "hands", "meeting", "fresh", "handshake", "raincoat", "partnership", "happiness", "staff", "career", "money", "good", "positive", "businessmen", "color", "agreement", "outside", "employee", "workplace", "finance", "talking", "fashionable", "head", "contemporary", "emotion", "phone", "full", "stylish", "body").mapIndexed { index, tag ->
                TagsEntity(id = index + 700, value = tag)
            }
        ),

        NewsItem(
            newsEntity = NewsEntity(
                id = 9,
                uuid = "56ae7e9b-c081-40b9-92f3-7cafc822466a",
                title = "Meteorite that hit Earth 3.26 billion years ago may have sparked good news for life, study reveals",
                snippet = "Source: Live Science\n\nHow life survived a meteorite bigger than the dinosaur killer\n\nEarly life survived one of Earth's most devastating impacts\n\n\n\nMeteorite im...",
                imageUrl = "https://static.toiimg.com/thumb/msid-121529982,width-1070,height-580,imgsize-41974,resizemode-75,overlay-toi_sw,pt-32,y_pad-40/photo.jpg",
                category = "science",
                isFeatured = false,
                source = "timesofindia.indiatimes.com",
                publishedDate = "31-05-2025"
            ),
            tags = listOf("ice", "star", "crystal", "space", "stars", "moon", "solid", "light", "night", "galaxy", "astronomy", "sky", "fantasy", "science", "design", "universe", "fountain", "water", "wallpaper", "planet", "winter", "texture", "snow", "bright", "pattern", "structure", "graphic", "cosmos", "holiday", "world", "celestial body", "backgrounds", "digital", "outer", "sun", "dark", "liquid", "surface", "rain", "backdrop", "close", "globe", "nebula", "color", "drop", "shape", "shiny", "earth", "art", "cold", "transparent", "weather", "black", "clear", "bubble", "abstraction", "future", "glow", "alien", "raindrop", "falling", "snowflake", "decoration", "glass", "year", "global", "clean", "environment", "fiction", "infinity", "splash", "new", "aqua", "season", "card", "glowing", "cool", "cosmic", "starry", "astrology", "atmosphere", "mystery", "ripple", "reflection", "clouds", "flowing", "energy", "sphere", "landscape", "futuristic", "wet", "natural", "creative", "solar", "wave", "deep", "drops", "field", "technology", "ocean", "horizon", "fresh", "sunset").mapIndexed { index, tag ->
                TagsEntity(id = index + 800, value = tag)
            }
        ),

        NewsItem(
            newsEntity = NewsEntity(
                id = 10,
                uuid = "321bf8f8-779a-47fe-8550-31155be874ee",
                title = "USA coach Hayes hails Yohannes' 'unbelievable maturity'",
                snippet = "Open Extended Reactions\n\nUnited States women's national team head coach Emma Hayes sung the praises of 17-year-old midfielder Lily Yohannes again on Friday, say...",
                imageUrl = "https://a1.espncdn.com/combiner/i?img=%2Fphoto%2F2025%2F0530%2Fr1500418_1296x729_16%2D9.jpg",
                category = "sports",
                isFeatured = false,
                source = "espn.com",
                publishedDate = "30-05-2025"
            ),
            tags = listOf("person", "man", "adult", "people", "male", "planner", "ball", "guy", "portrait", "handsome", "lifestyle", "game equipment", "happy", "smile", "businessman", "smiling", "professional", "business", "suit", "sport", "confident", "casual", "outdoor", "attractive", "outdoors", "face", "trainer", "active", "looking", "standing", "office", "back", "20s", "shirt", "equipment", "outside", "fitness", "men", "black", "businesspeople", "day", "pretty", "happiness", "health", "executive", "fit", "one", "cheerful", "corporate", "alone", "businesswoman", "exercise", "work", "park", "indoors", "healthy", "king", "color", "women", "model", "leisure", "single", "job", "modern", "elegant", "training", "positive", "city", "holding", "hand", "vertical", "couple", "workout", "clothing", "smart", "rugby ball", "youth", "successful", "indoor", "fun", "brunette", "cute", "formal", "sitting", "serious", "elegance", "gray", "sexy", "posing", "athlete", "exercising", "expression", "energy", "fashion", "student", "mature", "camera", "joyful", "room", "success", "body", "bright", "summer", "working").mapIndexed { index, tag ->
                TagsEntity(id = index + 900, value = tag)
            }
        ),

        NewsItem(
            newsEntity = NewsEntity(
                id = 11,
                uuid = "d9672812-8db6-4248-8098-16434346e78b",
                title = "California Democrats call for reinstatement of National Weather Service staff",
                snippet = "Create your free profile or log in to save this article\n\nCreate your free profile or log in to save this article\n\nCalifornia House Democrats on Friday demanded ...",
                imageUrl = "https://media-cldnry.s-nbcnews.com/image/upload/t_nbcnews-fp-1200-630,f_auto,q_auto:best/rockcms/2025-05/250529-altadena-fire-vl-512p-5a5c40.jpg",
                category = "science",
                isFeatured = false,
                source = "nbcnews.com",
                publishedDate = "30-05-2025"
            ),
            tags = listOf("cemetery", "landscape", "pier", "water", "sky", "travel", "sea", "ocean", "scenic", "boat", "shore", "city", "tree", "structure", "support", "tourism", "outdoor", "rural", "beach", "coast", "clouds", "marina", "river", "winter", "snow", "summer", "house", "weather", "season", "scene", "town", "plant", "device", "vacation", "ship", "architecture", "village", "stone", "harbor", "reflection", "old", "shovel", "building", "field", "fence", "boats", "sand", "fishing", "cold", "day", "light", "wood", "environment", "transportation", "wharf", "wooden", "lakeside", "urban", "cloud", "holiday", "seaside", "skyline", "industry", "cityscape", "waterfront", "lake", "outdoors", "landmark", "scenery", "sunset", "factory", "natural", "forest", "stile", "dock", "port", "frozen", "land", "relax", "bridge", "bay", "sunrise", "park", "peaceful", "calm", "barrier", "color", "tower", "farm", "trees", "vessel", "tool", "wheeled vehicle", "country").mapIndexed { index, tag ->
                TagsEntity(id = index + 1000, value = tag)
            }
        )
    )
}