<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0"
    xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

  <xsl:output method="html" indent="yes"/>

  <xsl:template match="/">
    <html>
      <head>
        <title>Plant Diseases and Remedies</title>
        <link rel="stylesheet" type="text/css" href="diseases.css"/>
      </head>
      <body>
        <h1>Plant Diseases and Their Remedies</h1>
        <div class="diseases">
          <xsl:for-each select="plantDiseases/disease">
            <div class="disease-card">
              <h2><xsl:value-of select="name"/></h2>
              <img>
                <xsl:attribute name="src">
                  <xsl:value-of select="image"/>
                </xsl:attribute>
              </img>
              <p><xsl:value-of select="description"/></p>
            </div>
          </xsl:for-each>
        </div>
      </body>
    </html>
  </xsl:template>

</xsl:stylesheet>
