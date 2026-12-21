# Java 21 çalıştırma ve geçiş notları

Bu dalda Maven, Gradle derlemesinin yerini aldı. Java 21 ve Maven 3.9 ile `mvn -B clean verify` çalıştırın. Docker için `docker build --platform linux/amd64 -t local/backend:review .` kullanın. Sunucu portu değişmedi. İmaj sayısal 10001 kullanıcısı ile başlar. Compose içinde kullanıcıyı root olarak zorlayan ayarı yayından önce kaldırın. Salt okunur kök dosya sistemiyle çalıştırırken /tmp için yazılabilir tmpfs sağlayın.

## Çalışma zamanı

Gerekli değişkenler `DB_USERNAME`, `DB_PASSWORD`. Gizli değerleri bir sır yöneticisinden süreç ortamına veya Spring configtree dizinine bağlayın. Docker build argümanına, kaynak koduna, komut satırına veya sürüm kontrolüne koymayın. Önceki geçmiş ve imajlardaki kimlik bilgilerini yetkili bakımda döndürün. Bu dalda hiçbir canlı hesap değiştirilmedi.

MySQL varsayılanı 10.114.0.4 TCP 3306, TOPTANCICEK ve sslMode=REQUIRED. Bu mod TLS zorunluluğu sağlar, sertifikadaki sunucu adını doğrulamaz. SPRING_DATASOURCE_URL üst ayarı kullanılıyorsa aynı özel adres ve TLS şartını koruyun. Güvenilen CA ve doğru SAN sağlandıktan sonra VERIFY_IDENTITY planlayın.

## En az yetki

Hibernate ddl-auto=none. Otomatik Liquibase geçişi yok. Şema değişikliklerini bakım adımında ayrı bir migrasyon hesabıyla uygulayın. Uygulama için yalnız 10.114.0.3 kaynağını kabul eden ve TLS zorunlu ayrı bir hesap planlayın. Global izin, DDL, FILE, SUPER ve GRANT OPTION vermeyin. İlk yetki taslağı aşağıdadır.

Ürün, kategori, banner ve görsel okumaları. Yönetim ve sipariş uçları için kullanılan tablo ve işlemlerle sınırlı yazma izni.

Önce sentetik verilerle ayrı MySQL ortamında gereken işlemleri ve yetki retlerini doğrulayın. Yeni hesabı tek serviste sınayın. Geri dönüşte önceki hesabın bağlantısını yalnız özel ağ üzerinden geri yükleyin. Bu dal dağıtım yapmaz. H2 testleri gerçek MySQL DDL uyumluluğunu veya dış hizmetleri doğrulamaz.

## GitHub denetimleri

PR kontrolü çalışma ağacını ve yeni commitleri redaksiyonlu tarar. Maven testlerinden sonra yerel imajın işletim sistemi ve Java paketlerini Syft ile listeler ve Trivy ile tarar. Yüksek veya kritik bulgu kontrolü başarısız kılar. İmaj yayınlanmaz.

COMMUNICATION_URL varsayılanı http://127.0.0.1:8081. Ayrı ağ alanlarında güvenilen servis adresini sağlayın.
