// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.waf_openapi20190910.models;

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
 * {@link DescribeRulesRequest} extends {@link RequestModel}
 *
 * <p>DescribeRulesRequest</p>
 */
public class DescribeRulesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ApplicationType")
    private Integer applicationType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CveIdKey")
    private String cveIdKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProtectionType")
    private Integer protectionType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Region")
    private String region;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RiskLevel")
    private Integer riskLevel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RuleGroupId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long ruleGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RuleIdKey")
    private String ruleIdKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceIp")
    private String sourceIp;

    private DescribeRulesRequest(Builder builder) {
        super(builder);
        this.applicationType = builder.applicationType;
        this.cveIdKey = builder.cveIdKey;
        this.instanceId = builder.instanceId;
        this.lang = builder.lang;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.protectionType = builder.protectionType;
        this.region = builder.region;
        this.regionId = builder.regionId;
        this.resourceGroupId = builder.resourceGroupId;
        this.riskLevel = builder.riskLevel;
        this.ruleGroupId = builder.ruleGroupId;
        this.ruleIdKey = builder.ruleIdKey;
        this.sourceIp = builder.sourceIp;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeRulesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return applicationType
     */
    public Integer getApplicationType() {
        return this.applicationType;
    }

    /**
     * @return cveIdKey
     */
    public String getCveIdKey() {
        return this.cveIdKey;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return protectionType
     */
    public Integer getProtectionType() {
        return this.protectionType;
    }

    /**
     * @return region
     */
    public String getRegion() {
        return this.region;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return resourceGroupId
     */
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    /**
     * @return riskLevel
     */
    public Integer getRiskLevel() {
        return this.riskLevel;
    }

    /**
     * @return ruleGroupId
     */
    public Long getRuleGroupId() {
        return this.ruleGroupId;
    }

    /**
     * @return ruleIdKey
     */
    public String getRuleIdKey() {
        return this.ruleIdKey;
    }

    /**
     * @return sourceIp
     */
    public String getSourceIp() {
        return this.sourceIp;
    }

    public static final class Builder extends Request.Builder<DescribeRulesRequest, Builder> {
        private Integer applicationType; 
        private String cveIdKey; 
        private String instanceId; 
        private String lang; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private Integer protectionType; 
        private String region; 
        private String regionId; 
        private String resourceGroupId; 
        private Integer riskLevel; 
        private Long ruleGroupId; 
        private String ruleIdKey; 
        private String sourceIp; 

        private Builder() {
            super();
        } 

        private Builder(DescribeRulesRequest request) {
            super(request);
            this.applicationType = request.applicationType;
            this.cveIdKey = request.cveIdKey;
            this.instanceId = request.instanceId;
            this.lang = request.lang;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.protectionType = request.protectionType;
            this.region = request.region;
            this.regionId = request.regionId;
            this.resourceGroupId = request.resourceGroupId;
            this.riskLevel = request.riskLevel;
            this.ruleGroupId = request.ruleGroupId;
            this.ruleIdKey = request.ruleIdKey;
            this.sourceIp = request.sourceIp;
        } 

        /**
         * <p>The application type. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: general</li>
         * <li><strong>1</strong>: WordPress</li>
         * <li><strong>2</strong>: DedeCMS</li>
         * <li><strong>3</strong>: Discuz</li>
         * <li><strong>4</strong>: phpCMS</li>
         * <li><strong>5</strong>: ECShop</li>
         * <li><strong>6</strong>: ShopEx</li>
         * <li><strong>7</strong>: Drupal</li>
         * <li><strong>8</strong>: Joomla</li>
         * <li><strong>9</strong>: MetInfo</li>
         * <li><strong>10</strong>: Struts2</li>
         * <li><strong>11</strong>: SpringBoot</li>
         * <li><strong>12</strong>: JBoss</li>
         * <li><strong>13</strong>: WebLogic</li>
         * <li><strong>14</strong>: WebSphere</li>
         * <li><strong>15</strong>: Tomcat</li>
         * <li><strong>16</strong>: ES</li>
         * <li><strong>17</strong>: ThinkPHP</li>
         * <li><strong>18</strong>: Fastjson</li>
         * <li><strong>19</strong>: ImageMagick</li>
         * <li><strong>20</strong>: PHPWind</li>
         * <li><strong>21</strong>: PHPAdmin</li>
         * <li><strong>99</strong>: other</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder applicationType(Integer applicationType) {
            this.putQueryParameter("ApplicationType", applicationType);
            this.applicationType = applicationType;
            return this;
        }

        /**
         * <p>CVE ID</p>
         * 
         * <strong>example:</strong>
         * <p>CVE-*-*5</p>
         */
        public Builder cveIdKey(String cveIdKey) {
            this.putQueryParameter("CveIdKey", cveIdKey);
            this.cveIdKey = cveIdKey;
            return this;
        }

        /**
         * <p>Instance ID of the Web Application Firewall (WAF) instance.</p>
         * <blockquote>
         * <p>You can call the <a href="https://help.aliyun.com/document_detail/433756.html">DescribeInstance</a> operation to query instance ID of the WAF instance.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>waf-cn-*</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The language of the rule name. Valid values:</p>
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
         * <p>The page number. Default value: <strong>1</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.putQueryParameter("PageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries to return on each page during paging for a paged query. Default value: <strong>10</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The protection type. Valid values:</p>
         * <ul>
         * <li><strong>11</strong>: SQL injection      </li>
         * <li><strong>12</strong>: cross-site scripting (XSS)              </li>
         * <li><strong>13</strong>: code execute    </li>
         * <li><strong>14</strong>: CRLF      </li>
         * <li><strong>15</strong>: local file inclusion (LFI) </li>
         * <li><strong>16</strong>: remote file inclusion (RFI)</li>
         * <li><strong>17</strong>: webshell             </li>
         * <li><strong>19</strong>: cross-site request forgery            </li>
         * <li><strong>20</strong>: other               </li>
         * <li><strong>21</strong>: SEMA</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>11</p>
         */
        public Builder protectionType(Integer protectionType) {
            this.putQueryParameter("ProtectionType", protectionType);
            this.protectionType = protectionType;
            return this;
        }

        /**
         * <p>The region ID. Valid values: </p>
         * <ul>
         * <li><strong>cn</strong>: Chinese mainland (default)</li>
         * <li><strong>cn-hongkong</strong>: outside the Chinese mainland</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>cn</p>
         */
        public Builder region(String region) {
            this.putQueryParameter("Region", region);
            this.region = region;
            return this;
        }

        /**
         * <p>The region where the WAF instance resides. Valid values:</p>
         * <ul>
         * <li><p><strong>cn-hangzhou</strong>: Chinese mainland</p>
         * </li>
         * <li><p><strong>ap-southeast-1</strong>: outside the Chinese mainland</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The ID of the resource group to which the WAF instance belongs in Resource Management. Default value: empty, which indicates the default resource group.</p>
         * <p>For more information about resource groups, see <a href="https://help.aliyun.com/document_detail/94485.html">Create a resource group</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-*</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.putQueryParameter("ResourceGroupId", resourceGroupId);
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * <p>The risk level of the check item to query. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: high risk</li>
         * <li><strong>1</strong>: medium risk</li>
         * <li><strong>2</strong>: low risk</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder riskLevel(Integer riskLevel) {
            this.putQueryParameter("RiskLevel", riskLevel);
            this.riskLevel = riskLevel;
            return this;
        }

        /**
         * <p>The ID of the regular expression rule group.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1012</p>
         */
        public Builder ruleGroupId(Long ruleGroupId) {
            this.putQueryParameter("RuleGroupId", ruleGroupId);
            this.ruleGroupId = ruleGroupId;
            return this;
        }

        /**
         * <p>The ID of the rule. Fuzzy search is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>1131*0</p>
         */
        public Builder ruleIdKey(String ruleIdKey) {
            this.putQueryParameter("RuleIdKey", ruleIdKey);
            this.ruleIdKey = ruleIdKey;
            return this;
        }

        /**
         * <p>The source IP address of the request. You do not need to specify this parameter. The system automatically obtains the value.</p>
         * 
         * <strong>example:</strong>
         * <p>42.84.<em>.</em></p>
         */
        public Builder sourceIp(String sourceIp) {
            this.putQueryParameter("SourceIp", sourceIp);
            this.sourceIp = sourceIp;
            return this;
        }

        @Override
        public DescribeRulesRequest build() {
            return new DescribeRulesRequest(this);
        } 

    } 

}
