// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sddp20260120.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link CreateAuditRuleRequest} extends {@link RequestModel}
 *
 * <p>CreateAuditRuleRequest</p>
 */
public class CreateAuditRuleRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AggConfig")
    private String aggConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Category")
    private Integer category;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Content")
    @com.aliyun.core.annotation.Validation(required = true)
    private String content;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ContentCategory")
    private Integer contentCategory;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MatchType")
    private Integer matchType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ModelRuleIds")
    private String modelRuleIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProductCode")
    private String productCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProductId")
    private Long productId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RiskLevelId")
    private Long riskLevelId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RuleType")
    private Integer ruleType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceIp")
    private String sourceIp;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StatExpress")
    private String statExpress;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Status")
    private Integer status;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SupportForm")
    private Integer supportForm;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Target")
    private String target;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateRuleIds")
    private String templateRuleIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WarnLevel")
    private Integer warnLevel;

    private CreateAuditRuleRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.aggConfig = builder.aggConfig;
        this.category = builder.category;
        this.content = builder.content;
        this.contentCategory = builder.contentCategory;
        this.description = builder.description;
        this.lang = builder.lang;
        this.matchType = builder.matchType;
        this.modelRuleIds = builder.modelRuleIds;
        this.name = builder.name;
        this.productCode = builder.productCode;
        this.productId = builder.productId;
        this.riskLevelId = builder.riskLevelId;
        this.ruleType = builder.ruleType;
        this.sourceIp = builder.sourceIp;
        this.statExpress = builder.statExpress;
        this.status = builder.status;
        this.supportForm = builder.supportForm;
        this.target = builder.target;
        this.templateRuleIds = builder.templateRuleIds;
        this.warnLevel = builder.warnLevel;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateAuditRuleRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return aggConfig
     */
    public String getAggConfig() {
        return this.aggConfig;
    }

    /**
     * @return category
     */
    public Integer getCategory() {
        return this.category;
    }

    /**
     * @return content
     */
    public String getContent() {
        return this.content;
    }

    /**
     * @return contentCategory
     */
    public Integer getContentCategory() {
        return this.contentCategory;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return matchType
     */
    public Integer getMatchType() {
        return this.matchType;
    }

    /**
     * @return modelRuleIds
     */
    public String getModelRuleIds() {
        return this.modelRuleIds;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return productCode
     */
    public String getProductCode() {
        return this.productCode;
    }

    /**
     * @return productId
     */
    public Long getProductId() {
        return this.productId;
    }

    /**
     * @return riskLevelId
     */
    public Long getRiskLevelId() {
        return this.riskLevelId;
    }

    /**
     * @return ruleType
     */
    public Integer getRuleType() {
        return this.ruleType;
    }

    /**
     * @return sourceIp
     */
    public String getSourceIp() {
        return this.sourceIp;
    }

    /**
     * @return statExpress
     */
    public String getStatExpress() {
        return this.statExpress;
    }

    /**
     * @return status
     */
    public Integer getStatus() {
        return this.status;
    }

    /**
     * @return supportForm
     */
    public Integer getSupportForm() {
        return this.supportForm;
    }

    /**
     * @return target
     */
    public String getTarget() {
        return this.target;
    }

    /**
     * @return templateRuleIds
     */
    public String getTemplateRuleIds() {
        return this.templateRuleIds;
    }

    /**
     * @return warnLevel
     */
    public Integer getWarnLevel() {
        return this.warnLevel;
    }

    public static final class Builder extends Request.Builder<CreateAuditRuleRequest, Builder> {
        private String regionId; 
        private String aggConfig; 
        private Integer category; 
        private String content; 
        private Integer contentCategory; 
        private String description; 
        private String lang; 
        private Integer matchType; 
        private String modelRuleIds; 
        private String name; 
        private String productCode; 
        private Long productId; 
        private Long riskLevelId; 
        private Integer ruleType; 
        private String sourceIp; 
        private String statExpress; 
        private Integer status; 
        private Integer supportForm; 
        private String target; 
        private String templateRuleIds; 
        private Integer warnLevel; 

        private Builder() {
            super();
        } 

        private Builder(CreateAuditRuleRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.aggConfig = request.aggConfig;
            this.category = request.category;
            this.content = request.content;
            this.contentCategory = request.contentCategory;
            this.description = request.description;
            this.lang = request.lang;
            this.matchType = request.matchType;
            this.modelRuleIds = request.modelRuleIds;
            this.name = request.name;
            this.productCode = request.productCode;
            this.productId = request.productId;
            this.riskLevelId = request.riskLevelId;
            this.ruleType = request.ruleType;
            this.sourceIp = request.sourceIp;
            this.statExpress = request.statExpress;
            this.status = request.status;
            this.supportForm = request.supportForm;
            this.target = request.target;
            this.templateRuleIds = request.templateRuleIds;
            this.warnLevel = request.warnLevel;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The aggregation configuration of the custom audit rule, which is a JSON character string.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;field&quot;:&quot;count&quot;,&quot;function&quot;:&quot;SUM&quot;,&quot;period&quot;:&quot;HOUR&quot;,&quot;operator&quot;:&quot;&gt;&quot;,&quot;value&quot;:100}</p>
         */
        public Builder aggConfig(String aggConfig) {
            this.putQueryParameter("AggConfig", aggConfig);
            this.aggConfig = aggConfig;
            return this;
        }

        /**
         * <p>The type of the content in the sensitive data detection rule. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: keyword</li>
         * <li><strong>2</strong>: regular expression</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder category(Integer category) {
            this.putQueryParameter("Category", category);
            this.category = category;
            return this;
        }

        /**
         * <p>The content of the sensitive data detection rule. Regular expressions or keywords are supported and used to match fields or text of sensitive data.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>(?:\D</p>
         */
        public Builder content(String content) {
            this.putQueryParameter("Content", content);
            this.content = content;
            return this;
        }

        /**
         * <p>The content type. Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: SQL injection exploitation attempt</li>
         * <li><strong>2</strong>: SQL injection bypass attempt</li>
         * <li><strong>3</strong>: stored procedure abuse</li>
         * <li><strong>4</strong>: buffer overflow</li>
         * <li><strong>5</strong>: error-based SQL injection</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder contentCategory(Integer contentCategory) {
            this.putQueryParameter("ContentCategory", contentCategory);
            this.contentCategory = contentCategory;
            return this;
        }

        /**
         * <p>The description of the rule.</p>
         * 
         * <strong>example:</strong>
         * <p>Multiple access attempts to unauthorized resources: the current threshold is set to 10</p>
         */
        public Builder description(String description) {
            this.putQueryParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The language of the data asset. Valid values:</p>
         * <ul>
         * <li><strong>zh</strong>: Chinese</li>
         * <li><strong>en</strong>: English</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The match type. Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: rule match</li>
         * <li><strong>2</strong>: dictionary match</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder matchType(Integer matchType) {
            this.putQueryParameter("MatchType", matchType);
            this.matchType = matchType;
            return this;
        }

        /**
         * <p>The IDs of the models for sensitive data auditing.</p>
         * 
         * <strong>example:</strong>
         * <p>1452</p>
         */
        public Builder modelRuleIds(String modelRuleIds) {
            this.putQueryParameter("ModelRuleIds", modelRuleIds);
            this.modelRuleIds = modelRuleIds;
            return this;
        }

        /**
         * <p>The name of the sensitive data detection rule. Fuzzy match is supported.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The name of the product to which the column data in the data asset table belongs. Valid values: <strong>MaxCompute</strong>, <strong>OSS</strong>, <strong>ADS</strong>, <strong>OTS</strong>, and <strong>RDS</strong></p>
         * 
         * <strong>example:</strong>
         * <p>MaxCompute</p>
         */
        public Builder productCode(String productCode) {
            this.putQueryParameter("ProductCode", productCode);
            this.productCode = productCode;
            return this;
        }

        /**
         * <p>The ID of the product to which the data asset belongs. Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: MaxCompute</li>
         * <li><strong>2</strong>: OSS</li>
         * <li><strong>3</strong>: ADS</li>
         * <li><strong>4</strong>: OTS</li>
         * <li><strong>5</strong>: RDS</li>
         * <li><strong>6</strong>: SELF_DB</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder productId(Long productId) {
            this.putQueryParameter("ProductId", productId);
            this.productId = productId;
            return this;
        }

        /**
         * <p>The sensitivity level ID of the sensitive data detection rule. Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: N/A: no sensitive data detected</li>
         * <li><strong>2</strong>: S1: level 1 sensitive data</li>
         * <li><strong>3</strong>: S2: level 2 sensitive data</li>
         * <li><strong>4</strong>: S3: level 3 sensitive data</li>
         * <li><strong>5</strong>: S4: level 4 sensitive data</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder riskLevelId(Long riskLevelId) {
            this.putQueryParameter("RiskLevelId", riskLevelId);
            this.riskLevelId = riskLevelId;
            return this;
        }

        /**
         * <p>The feature type of the rule. Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: data detection rule.</li>
         * <li><strong>2</strong>: audit rule.</li>
         * <li><strong>3</strong>: outlier detection rule.</li>
         * <li><strong>99</strong>: custom rule.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder ruleType(Integer ruleType) {
            this.putQueryParameter("RuleType", ruleType);
            this.ruleType = ruleType;
            return this;
        }

        /**
         * <p><strong>[Deprecated]</strong> This parameter is deprecated.</p>
         * 
         * <strong>example:</strong>
         * <p>106.11.XX.XX</p>
         */
        public Builder sourceIp(String sourceIp) {
            this.putQueryParameter("SourceIp", sourceIp);
            this.sourceIp = sourceIp;
            return this;
        }

        /**
         * <p>The statistical expression.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;time&quot;:&quot;24&quot;,&quot;groupby&quot;:&quot;1003&quot;,&quot;having&quot;:[{&quot;key&quot;:&quot;2001&quot;,&quot;value&quot;:&quot;50&quot;}]}</p>
         */
        public Builder statExpress(String statExpress) {
            this.putQueryParameter("StatExpress", statExpress);
            this.statExpress = statExpress;
            return this;
        }

        /**
         * <p>Specifies whether to enable or disable the detection feature of the sensitive data detection rule. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: disabled  </li>
         * <li><strong>1</strong>: enabled</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder status(Integer status) {
            this.putQueryParameter("Status", status);
            this.status = status;
            return this;
        }

        /**
         * <p>The type of assets supported by the rule. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: all assets</li>
         * <li><strong>1</strong>: structured assets</li>
         * <li><strong>2</strong>: unstructured assets</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder supportForm(Integer supportForm) {
            this.putQueryParameter("SupportForm", supportForm);
            this.supportForm = supportForm;
            return this;
        }

        /**
         * <p>The code of the target product. Valid values: <strong>MaxCompute</strong>, <strong>OSS</strong>, <strong>ADS</strong>, <strong>OTS</strong>, and <strong>RDS</strong></p>
         * 
         * <strong>example:</strong>
         * <p>MaxCompute</p>
         */
        public Builder target(String target) {
            this.putQueryParameter("Target", target);
            this.target = target;
            return this;
        }

        /**
         * <p>The IDs of the templates for sensitive data auditing.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder templateRuleIds(String templateRuleIds) {
            this.putQueryParameter("TemplateRuleIds", templateRuleIds);
            this.templateRuleIds = templateRuleIds;
            return this;
        }

        /**
         * <p>The risk level. Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: low risk</li>
         * <li><strong>2</strong>: medium risk</li>
         * <li><strong>3</strong>: high risk</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder warnLevel(Integer warnLevel) {
            this.putQueryParameter("WarnLevel", warnLevel);
            this.warnLevel = warnLevel;
            return this;
        }

        @Override
        public CreateAuditRuleRequest build() {
            return new CreateAuditRuleRequest(this);
        } 

    } 

}
