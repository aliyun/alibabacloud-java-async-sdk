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
 * {@link DescribeProtectionModuleRulesRequest} extends {@link RequestModel}
 *
 * <p>DescribeProtectionModuleRulesRequest</p>
 */
public class DescribeProtectionModuleRulesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DefenseType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String defenseType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Domain")
    private String domain;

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
    @com.aliyun.core.annotation.NameInMap("Query")
    private String query;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
    private String resourceGroupId;

    private DescribeProtectionModuleRulesRequest(Builder builder) {
        super(builder);
        this.defenseType = builder.defenseType;
        this.domain = builder.domain;
        this.instanceId = builder.instanceId;
        this.lang = builder.lang;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.query = builder.query;
        this.regionId = builder.regionId;
        this.resourceGroupId = builder.resourceGroupId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeProtectionModuleRulesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return defenseType
     */
    public String getDefenseType() {
        return this.defenseType;
    }

    /**
     * @return domain
     */
    public String getDomain() {
        return this.domain;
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
     * @return query
     */
    public String getQuery() {
        return this.query;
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

    public static final class Builder extends Request.Builder<DescribeProtectionModuleRulesRequest, Builder> {
        private String defenseType; 
        private String domain; 
        private String instanceId; 
        private String lang; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String query; 
        private String regionId; 
        private String resourceGroupId; 

        private Builder() {
            super();
        } 

        private Builder(DescribeProtectionModuleRulesRequest request) {
            super(request);
            this.defenseType = request.defenseType;
            this.domain = request.domain;
            this.instanceId = request.instanceId;
            this.lang = request.lang;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.query = request.query;
            this.regionId = request.regionId;
            this.resourceGroupId = request.resourceGroupId;
        } 

        /**
         * <p>The type of the protection feature configuration to query. Valid values:</p>
         * <ul>
         * <li><p><strong>waf-codec</strong>: queries the decoding settings of the rule DPI engine.</p>
         * </li>
         * <li><p><strong>tamperproof</strong>: queries the website tamper-proofing rule configurations.</p>
         * </li>
         * <li><p><strong>dlp</strong>: queries the sensitive information leakage prevention rule configurations.</p>
         * </li>
         * <li><p><strong>ng_account</strong>: queries the account security rule configurations.</p>
         * </li>
         * <li><p><strong>bot_crawler</strong>: queries the allowed crawler rule configurations.</p>
         * </li>
         * <li><p><strong>bot_intelligence</strong>: queries the bot threat intelligence rule configurations.</p>
         * </li>
         * <li><p><strong>antifraud</strong>: queries the data risk control protection request configurations.</p>
         * </li>
         * <li><p><strong>antifraud_js</strong>: queries the data risk control JavaScript insertion page configurations.</p>
         * </li>
         * <li><p><strong>bot_algorithm</strong>: queries the intelligent algorithm rule configurations.</p>
         * </li>
         * <li><p><strong>bot_wxbb_pkg</strong>: queries the version protection rules for app protection.</p>
         * </li>
         * <li><p><strong>bot_wxbb</strong>: queries the path protection rules for app protection.</p>
         * </li>
         * <li><p><strong>ac_blacklist</strong>: queries the IP blacklist rule configurations.</p>
         * </li>
         * <li><p><strong>ac_highfreq</strong>: queries the automatic IP address blocking rule configurations for high-frequency web attacks.</p>
         * </li>
         * <li><p><strong>ac_dirscan</strong>: queries the folder scan protection rule configurations.</p>
         * </li>
         * <li><p><strong>ac_custom</strong>: queries the custom protection policy rule configurations.</p>
         * </li>
         * <li><p><strong>whitelist</strong>: queries the whitelist rule configurations.</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ac_highfreq</p>
         */
        public Builder defenseType(String defenseType) {
            this.putQueryParameter("DefenseType", defenseType);
            this.defenseType = defenseType;
            return this;
        }

        /**
         * <p>The domain name to query. Details:</p>
         * <ul>
         * <li><p>If the <strong>DefenseType</strong> setting is a value other than <strong>ng_account</strong> (which means you are querying website protection settings other than account security rules), you must specify this parameter.</p>
         * <blockquote>
         * <p>You can invoke <a href="https://help.aliyun.com/document_detail/255880.html">DescribeDomainList</a> to query all domain names that are added to WAF.</p>
         * </blockquote>
         * </li>
         * <li><p>If the <strong>DefenseType</strong> setting is <strong>ng_account</strong> (which means you are querying account security rules), do not specify this parameter. Otherwise, an error message is returned.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p><a href="http://www.aliyundoc.com">www.aliyundoc.com</a></p>
         */
        public Builder domain(String domain) {
            this.putQueryParameter("Domain", domain);
            this.domain = domain;
            return this;
        }

        /**
         * <p>The ID of the WAF instance.</p>
         * <blockquote>
         * <p>You can call <a href="https://help.aliyun.com/document_detail/140857.html">DescribeInstanceInfo</a> to query the ID of the current WAF instance.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>waf_elasticity-cn-0xldbqt****</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The language of the rule name. Valid values:</p>
         * <ul>
         * <li><strong>zh</strong>: Chinese.</li>
         * <li><strong>en</strong>: English.</li>
         * <li><strong>ja</strong>: Japanese.</li>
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
         * <p>The page number of the current page during paging. Default value: <strong>1</strong>.</p>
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
         * <p>The number of rules to return on each page during paging. Default value: <strong>10</strong>.</p>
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
         * <p>The settings for the filtering and sorting of rules, expressed as a JSON format string. The JSON string contains the following parameters:</p>
         * <blockquote>
         * <p>This parameter must use the Base64 encoding format. Construct a JSON format string based on the following parameter description and then transform it into the Base64 encoding format.</p>
         * </blockquote>
         * <ul>
         * <li><p><strong>filter</strong>: JSON format string | Optional | The filter conditions, described as a JSON string format that contains the following parameters:</p>
         * <ul>
         * <li><p><strong>nameId</strong>: String | Optional | Queries rules whose rule ID is equal to this value or whose rule name contains this value.</p>
         * </li>
         * <li><p><strong>scene</strong>: String | Optional | The settings for the protection module to query. The valid values are the same as those of the <strong>DefenseType</strong> parameter.</p>
         * </li>
         * <li><p><strong>enabled</strong>: Boolean | Optional | The settings for the rule status to query. Valid values:</p>
         * <ul>
         * <li><p><strong>false</strong>: disabled.</p>
         * </li>
         * <li><p><strong>true</strong>: enabled.</p>
         * </li>
         * </ul>
         * </li>
         * <li><p><strong>status</strong>: Integer | Optional | The settings for the rule status to query. This parameter has the same meaning as the <strong>enabled</strong> parameter. Valid values:</p>
         * <ul>
         * <li><p><strong>0</strong>: disabled.</p>
         * </li>
         * <li><p><strong>1</strong>: enabled.</p>
         * </li>
         * </ul>
         * </li>
         * <li><p><strong>ruleId</strong>: Integer | Optional | The settings for the rule ID to query.</p>
         * </li>
         * <li><p><strong>ruleIdList</strong>: Array | Optional | The settings for the list of rule IDs to query. Separate multiple rule IDs with commas (,).</p>
         * </li>
         * <li><p><strong>sceneList</strong>: Array | Optional | The settings for the list of protection modules to query. The valid values are the same as those of the <strong>DefenseType</strong> parameter. Separate multiple protection modules with commas (,).</p>
         * </li>
         * <li><p><strong>originList</strong>: Array | Optional | The settings for the rule sources. Valid values: <strong>system</strong> (automatically generated by the system) and <strong>custom</strong> (manually created). Separate multiple sources with commas (,).</p>
         * </li>
         * <li><p><strong>tag</strong>: String | Optional | If the settings for the protection module to query is the Protection whitelist (<strong>whitelist</strong>), you can use this parameter to query whitelist rules that skip detection for a specified module. For the valid values and meanings of the <strong>tag</strong> parameter, see the description of whitelist rule configurations in the response parameters.</p>
         * </li>
         * <li><p><strong>origin</strong>: String | Optional | If the settings for the protection module to query is the Protection whitelist (<strong>whitelist</strong>), you can use this parameter to query whitelist rules automatically added by the WAF intelligent rule hosting feature. Set the value to <strong>ai</strong>. If you do not set this parameter, all whitelist rules are queried, including manually added rules and rules automatically added by the intelligent rule hosting feature.</p>
         * </li>
         * <li><p><strong>category</strong>: String | Optional | If the settings for the protection module to query is the Protection whitelist (<strong>whitelist</strong>), you can use this parameter to query a specified whitelist categorization. Valid values:</p>
         * <ul>
         * <li><p><strong>waf</strong>: website whitelist.</p>
         * </li>
         * <li><p><strong>ws</strong>: web intrusion prevention whitelist.</p>
         * </li>
         * <li><p><strong>ac</strong>: access control or throttling whitelist.</p>
         * </li>
         * <li><p><strong>ds</strong>: data security whitelist.</p>
         * </li>
         * </ul>
         * </li>
         * </ul>
         * </li>
         * <li><p><strong>orderBy</strong>: String | Optional | The sorting field. Valid values:</p>
         * <ul>
         * <li><p><strong>action</strong>: the action of the rule. This value is valid only when you query custom protection policy rules.</p>
         * </li>
         * <li><p><strong>gmt_modified</strong>: the last modification time. This is the default value.</p>
         * </li>
         * <li><p><strong>name</strong>: the rule name.</p>
         * </li>
         * <li><p><strong>status</strong>: the rule status.</p>
         * </li>
         * </ul>
         * </li>
         * <li><p><strong>desc</strong>: Boolean | Optional | Specifies whether to sort the rules in descending order. Valid values:</p>
         * <ul>
         * <li><p><strong>false</strong>: sorts the rules in ascending order.</p>
         * </li>
         * <li><p><strong>true</strong>: sorts the rules in descending order. This is the default value.</p>
         * </li>
         * </ul>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>e2ZpbHRlcjp7InJ1bGVJZCI6NDI3NTV9LG9yZGVyQnk6ImdtdF9tb2RpZmllZCIsZGVzYzp0cnVlfQ==</p>
         */
        public Builder query(String query) {
            this.putQueryParameter("Query", query);
            this.query = query;
            return this;
        }

        /**
         * <p>The region where the WAF instance resides. Valid values:</p>
         * <ul>
         * <li><p><strong>cn-hangzhou</strong>: the Chinese mainland.</p>
         * </li>
         * <li><p><strong>ap-southeast-1</strong>: outside the Chinese mainland.</p>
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
         * <p>The ID of the resource group to which the WAF instance belongs in Resource Management.</p>
         * <p>If you do not specify this parameter, the default resource group is used.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-acfm2pz25js****</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.putQueryParameter("ResourceGroupId", resourceGroupId);
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        @Override
        public DescribeProtectionModuleRulesRequest build() {
            return new DescribeProtectionModuleRulesRequest(this);
        } 

    } 

}
