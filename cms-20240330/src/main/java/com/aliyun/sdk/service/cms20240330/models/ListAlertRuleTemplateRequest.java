// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link ListAlertRuleTemplateRequest} extends {@link RequestModel}
 *
 * <p>ListAlertRuleTemplateRequest</p>
 */
public class ListAlertRuleTemplateRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("alertType")
    private String alertType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("datasource")
    private String datasource;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("filterBody")
    private String filterBody;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("isSystem")
    private Integer isSystem;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("label")
    private String label;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("labels")
    private String labels;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("namespace")
    private String namespace;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("pageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("pageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("productCategory")
    private String productCategory;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("resourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("scenes")
    private String scenes;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("schemaVersion")
    private String schemaVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("subType")
    private String subType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("tags")
    private java.util.List<Tag> tags;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("templateName")
    private String templateName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("uuid")
    private String uuid;

    private ListAlertRuleTemplateRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.alertType = builder.alertType;
        this.datasource = builder.datasource;
        this.filterBody = builder.filterBody;
        this.isSystem = builder.isSystem;
        this.label = builder.label;
        this.labels = builder.labels;
        this.lang = builder.lang;
        this.maxResults = builder.maxResults;
        this.namespace = builder.namespace;
        this.nextToken = builder.nextToken;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.productCategory = builder.productCategory;
        this.resourceGroupId = builder.resourceGroupId;
        this.scenes = builder.scenes;
        this.schemaVersion = builder.schemaVersion;
        this.subType = builder.subType;
        this.tags = builder.tags;
        this.templateName = builder.templateName;
        this.uuid = builder.uuid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAlertRuleTemplateRequest create() {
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
     * @return alertType
     */
    public String getAlertType() {
        return this.alertType;
    }

    /**
     * @return datasource
     */
    public String getDatasource() {
        return this.datasource;
    }

    /**
     * @return filterBody
     */
    public String getFilterBody() {
        return this.filterBody;
    }

    /**
     * @return isSystem
     */
    public Integer getIsSystem() {
        return this.isSystem;
    }

    /**
     * @return label
     */
    public String getLabel() {
        return this.label;
    }

    /**
     * @return labels
     */
    public String getLabels() {
        return this.labels;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return namespace
     */
    public String getNamespace() {
        return this.namespace;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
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
     * @return productCategory
     */
    public String getProductCategory() {
        return this.productCategory;
    }

    /**
     * @return resourceGroupId
     */
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    /**
     * @return scenes
     */
    public String getScenes() {
        return this.scenes;
    }

    /**
     * @return schemaVersion
     */
    public String getSchemaVersion() {
        return this.schemaVersion;
    }

    /**
     * @return subType
     */
    public String getSubType() {
        return this.subType;
    }

    /**
     * @return tags
     */
    public java.util.List<Tag> getTags() {
        return this.tags;
    }

    /**
     * @return templateName
     */
    public String getTemplateName() {
        return this.templateName;
    }

    /**
     * @return uuid
     */
    public String getUuid() {
        return this.uuid;
    }

    public static final class Builder extends Request.Builder<ListAlertRuleTemplateRequest, Builder> {
        private String regionId; 
        private String alertType; 
        private String datasource; 
        private String filterBody; 
        private Integer isSystem; 
        private String label; 
        private String labels; 
        private String lang; 
        private Integer maxResults; 
        private String namespace; 
        private String nextToken; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String productCategory; 
        private String resourceGroupId; 
        private String scenes; 
        private String schemaVersion; 
        private String subType; 
        private java.util.List<Tag> tags; 
        private String templateName; 
        private String uuid; 

        private Builder() {
            super();
        } 

        private Builder(ListAlertRuleTemplateRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.alertType = request.alertType;
            this.datasource = request.datasource;
            this.filterBody = request.filterBody;
            this.isSystem = request.isSystem;
            this.label = request.label;
            this.labels = request.labels;
            this.lang = request.lang;
            this.maxResults = request.maxResults;
            this.namespace = request.namespace;
            this.nextToken = request.nextToken;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.productCategory = request.productCategory;
            this.resourceGroupId = request.resourceGroupId;
            this.scenes = request.scenes;
            this.schemaVersion = request.schemaVersion;
            this.subType = request.subType;
            this.tags = request.tags;
            this.templateName = request.templateName;
            this.uuid = request.uuid;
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
         * <p>The filter condition for the alert type. Performs an exact match on the alertType of the template. Examples: SLS, APM, Prometheus, CMS, and RUM.</p>
         * 
         * <strong>example:</strong>
         * <p>CMS</p>
         */
        public Builder alertType(String alertType) {
            this.putQueryParameter("alertType", alertType);
            this.alertType = alertType;
            return this;
        }

        /**
         * <p>The filter condition for the data source type. Performs an exact match and ignores case. A non-empty filter.datasourceType.eq in filterBody takes precedence over this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>PROMETHEUS</p>
         */
        public Builder datasource(String datasource) {
            this.putQueryParameter("datasource", datasource);
            this.datasource = datasource;
            return this;
        }

        /**
         * <p>The combined filter conditions in the form of a JSON string. Supports filter.datasourceType.eq, as well as entityDomain.eq, entityType.in, entityType.notIn, namespace.eq, and productCategory.eq under filter.observeResourceConfig. Conditions at the same level are combined by using the AND logic. Non-empty conditions for the data source, namespace, and service category take precedence over the corresponding query parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;filter&quot;:{&quot;datasourceType&quot;:{&quot;eq&quot;:&quot;PROMETHEUS&quot;}}}</p>
         */
        public Builder filterBody(String filterBody) {
            this.putQueryParameter("filterBody", filterBody);
            this.filterBody = filterBody;
            return this;
        }

        /**
         * <p>The source of the template. A value of 0 indicates custom templates of the current user, including synchronized ARMS templates. A value of 1 indicates system templates. Default value: 0.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder isSystem(Integer isSystem) {
            this.putQueryParameter("isSystem", isSystem);
            this.isSystem = isSystem;
            return this;
        }

        /**
         * <p>The compatible label filter parameter. The value is a JSON object string consisting of label key-value pairs. Multiple key-value pairs must be matched at the same time. If the labels parameter is also specified and not empty, the labels parameter takes precedence.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;env&quot;:&quot;prod&quot;}</p>
         */
        public Builder label(String label) {
            this.putQueryParameter("label", label);
            this.label = label;
            return this;
        }

        /**
         * <p>The label filter condition.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;env&quot;:&quot;prod&quot;}</p>
         */
        public Builder labels(String labels) {
            this.putQueryParameter("labels", labels);
            this.labels = labels;
            return this;
        }

        /**
         * <p>The display language for system templates. This parameter takes effect only when isSystem is set to 1. A value of zh indicates Chinese, and en indicates English. Default value: zh. Values such as en-US and en_US are also processed as English. Other values fall back to Chinese.</p>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>This parameter is not used for pagination in the current template query. Use pageSize to specify the number of items per page.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.putQueryParameter("maxResults", maxResults);
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The CloudMonitor product namespace of the template. Performs an exact match based on the value. If this parameter is not specified, no filtering is performed based on the namespace.</p>
         * 
         * <strong>example:</strong>
         * <p>acs_ecs_dashboard</p>
         */
        public Builder namespace(String namespace) {
            this.putQueryParameter("namespace", namespace);
            this.namespace = namespace;
            return this;
        }

        /**
         * <p>This parameter is not used for pagination in the current template query. Use pageNumber to specify the page number.</p>
         * 
         * <strong>example:</strong>
         * <p>Mit2bmtzZGpodDQzby01dTQ5OHU2aGZkanMma2J2Z2ZqZXI=</p>
         */
        public Builder nextToken(String nextToken) {
            this.putQueryParameter("nextToken", nextToken);
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The page number for the paging query. Default value: 1. If you specify 0, the value is processed as 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.putQueryParameter("pageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of templates to return per page. Default value: 20. If you specify a value less than 1, the value is processed as 20. If you specify a value greater than 100, the value is processed as 100.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("pageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The cloud service category of the template. Performs an exact match based on the value. If this parameter is not specified, no filtering is performed based on the service category.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs</p>
         */
        public Builder productCategory(String productCategory) {
            this.putQueryParameter("productCategory", productCategory);
            this.productCategory = productCategory;
            return this;
        }

        /**
         * <p>The exact filter condition based on the resource group to which the custom v2 template belongs. This condition is executed together with tag and business conditions before pagination. System and Runbook templates do not match resource group conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-example</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.putQueryParameter("resourceGroupId", resourceGroupId);
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * <p>The keyword for filtering applicable scenarios of the template. Performs a partial match on the scenario content.</p>
         * 
         * <strong>example:</strong>
         * <p>Runbook</p>
         */
        public Builder scenes(String scenes) {
            this.putQueryParameter("scenes", scenes);
            this.scenes = scenes;
            return this;
        }

        /**
         * <p>The historical compatibility parameter. This parameter is not used for filtering and does not change the response format. The returned ruleConfigs uniformly use the v2 format.</p>
         * 
         * <strong>example:</strong>
         * <p>v2</p>
         */
        public Builder schemaVersion(String schemaVersion) {
            this.putQueryParameter("schemaVersion", schemaVersion);
            this.schemaVersion = schemaVersion;
            return this;
        }

        /**
         * <p>The filter condition for the template subtype. Performs an exact match on the subType of the template.</p>
         * 
         * <strong>example:</strong>
         * <p>acs.ecs.instance</p>
         */
        public Builder subType(String subType) {
            this.putQueryParameter("subType", subType);
            this.subType = subType;
            return this;
        }

        /**
         * <p>The JSON array of user tags, such as [{&quot;key&quot;:&quot;env&quot;,&quot;value&quot;:&quot;prod&quot;}]. You can specify up to 20 tags. The key and value can be up to 64 characters in length. The key cannot be empty, duplicate, start with an underscore (_), or be acs:rm:rgId. All tag and resource group conditions are matched by using the exact AND logic and are executed together with existing business filters before pagination. System and Runbook templates do not match tag conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;key&quot;:&quot;env&quot;,&quot;value&quot;:&quot;prod&quot;}]</p>
         */
        public Builder tags(java.util.List<Tag> tags) {
            String tagsShrink = shrink(tags, "tags", "json");
            this.putQueryParameter("tags", tagsShrink);
            this.tags = tags;
            return this;
        }

        /**
         * <p>The keyword for filtering template names. Performs a partial match on the template name.</p>
         * 
         * <strong>example:</strong>
         * <p>ECS CPU usage alert template</p>
         */
        public Builder templateName(String templateName) {
            this.putQueryParameter("templateName", templateName);
            this.templateName = templateName;
            return this;
        }

        /**
         * <p>The UUID of the template. If this parameter is not empty, an exact query is performed based on the UUID, and other filter and pagination conditions are ignored. Only templates that you have permissions to read are returned, and a maximum of one result is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>template-2a5f9e12-9e4c-4eb4-96e5-22f64e46b213</p>
         */
        public Builder uuid(String uuid) {
            this.putQueryParameter("uuid", uuid);
            this.uuid = uuid;
            return this;
        }

        @Override
        public ListAlertRuleTemplateRequest build() {
            return new ListAlertRuleTemplateRequest(this);
        } 

    } 

}
