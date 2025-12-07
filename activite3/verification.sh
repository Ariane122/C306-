#!/bin/bash
# Script de vérification complète du projet

echo "=========================================="
echo "  VÉRIFICATION COMPLÈTE DU PROJET"
echo "=========================================="
echo ""

# Configuration Java 17
export JAVA_HOME=$(/usr/libexec/java_home -v 17)

# 1. Checkstyle
echo "1. CHECKSTYLE..."
mvn checkstyle:check > /tmp/checkstyle.log 2>&1
if grep -q "0 Checkstyle violations" /tmp/checkstyle.log; then
    echo "   ✅ Checkstyle: 0 violation"
else
    echo "   ❌ Checkstyle: ERREURS DÉTECTÉES"
    grep "violations" /tmp/checkstyle.log | tail -1
fi

# 2. PMD
echo ""
echo "2. PMD..."
mvn pmd:check > /tmp/pmd.log 2>&1
if grep -q "You have 0 PMD violations" /tmp/pmd.log || ! grep -q "violations" /tmp/pmd.log; then
    echo "   ✅ PMD: 0 violation"
else
    echo "   ❌ PMD: ERREURS DÉTECTÉES"
    grep "violations" /tmp/pmd.log | tail -1
fi

# 3. SpotBugs
echo ""
echo "3. SPOTBUGS..."
mvn spotbugs:check > /tmp/spotbugs.log 2>&1
if grep -q "BUILD SUCCESS" /tmp/spotbugs.log; then
    echo "   ✅ SpotBugs: 0 erreur"
else
    echo "   ❌ SpotBugs: ERREURS DÉTECTÉES"
fi

# 4. Tests
echo ""
echo "4. TESTS..."
mvn test > /tmp/tests.log 2>&1
TESTS_RUN=$(grep "Tests run:" /tmp/tests.log | tail -1)
if grep -q "BUILD SUCCESS" /tmp/tests.log; then
    echo "   ✅ Tests: $TESTS_RUN"
else
    echo "   ❌ Tests: ÉCHECS DÉTECTÉS"
    grep -E "(FAILURE|ERROR)" /tmp/tests.log | head -3
fi

# 5. Couverture JaCoCo
echo ""
echo "5. COUVERTURE JACOCO..."
mvn clean test jacoco:report > /tmp/jacoco.log 2>&1
if [ -f target/site/jacoco/index.html ]; then
    COVERAGE=$(grep -o "Total.*%" target/site/jacoco/index.html | head -1 | sed 's/.*\([0-9]*\)%.*/\1%/' || echo "N/A")
    echo "   ✅ Couverture: $COVERAGE"
else
    echo "   ⚠️  Rapport JaCoCo non généré"
fi

# 6. Génération du site
echo ""
echo "6. GÉNÉRATION DU SITE MAVEN..."
mvn site > /tmp/site.log 2>&1
if grep -q "BUILD SUCCESS" /tmp/site.log; then
    echo "   ✅ Site généré avec succès"
    echo ""
    echo "📊 Rapports disponibles dans: target/site/"
    echo "   - Checkstyle: target/site/checkstyle.html"
    echo "   - PMD: target/site/pmd.html"
    echo "   - SpotBugs: target/site/spotbugs.html"
    echo "   - JaCoCo: target/site/jacoco/index.html"
else
    echo "   ❌ Erreur lors de la génération du site"
fi

echo ""
echo "=========================================="
echo "  VÉRIFICATION TERMINÉE"
echo "=========================================="

