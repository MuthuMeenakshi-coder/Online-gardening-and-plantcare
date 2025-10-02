<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0"
  xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

  <xsl:output method="html" encoding="UTF-8" indent="yes"/>

  <xsl:template match="/">
    <html>
      <head>
        <title>Gardening Tips</title>
        <style>
          body {
            font-family: Arial, sans-serif;
            background-color: #e8f5e9;
            margin: 20px;
          }
          h1 {
            color: green;
            text-align: center;
          }
          .tips {
            display: flex;
            flex-wrap: wrap;
            gap: 20px;
            justify-content: center;
          }
          .tip {
            background-color: #fff;
            border: 1px solid #ccc;
            border-radius: 10px;
            padding: 15px;
            width: 300px;
            box-shadow: 2px 2px 8px #aaa;
          }
          img {
            width: 100%;
            border-radius: 5px;
            margin-top: 10px;
          }
        </style>
      </head>
      <body>
        <h1>Gardening Tips</h1>
        <div class="tips">
          <xsl:for-each select="gardeningTips/tip">
            <div class="tip">
              <h2><xsl:value-of select="title"/></h2>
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
