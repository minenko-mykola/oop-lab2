<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    <xsl:output method="xml" indent="yes" encoding="UTF-8"/>

    <xsl:template match="/*">
        <GroupedWeapons>
            <xsl:for-each select="Gun[not(Origin = preceding::Gun/Origin)]">
                <xsl:variable name="currentOrigin" select="Origin"/>

                <!-- Динамічно створюємо тег з назвою країни (наприклад, <USSR>, <Austria>) -->
                <xsl:element name="{$currentOrigin}">
                    <xsl:for-each select="//Gun[Origin = $currentOrigin]">
                        <xsl:copy-of select="."/>
                    </xsl:for-each>
                </xsl:element>

            </xsl:for-each>
        </GroupedWeapons>
    </xsl:template>

</xsl:stylesheet>