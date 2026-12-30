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
 * {@link AlertRuleTemplateBody} extends {@link TeaModel}
 *
 * <p>AlertRuleTemplateBody</p>
 */
public class AlertRuleTemplateBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("labels")
    private String labels;

    @com.aliyun.core.annotation.NameInMap("resourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.NameInMap("ruleConfigs")
    private String ruleConfigs;

    @com.aliyun.core.annotation.NameInMap("scenes")
    private String scenes;

    @com.aliyun.core.annotation.NameInMap("schemaVersion")
    private String schemaVersion;

    @com.aliyun.core.annotation.NameInMap("status")
    private Integer status;

    @com.aliyun.core.annotation.NameInMap("tags")
    private java.util.List<Tag> tags;

    @com.aliyun.core.annotation.NameInMap("templateName")
    private String templateName;

    private AlertRuleTemplateBody(Builder builder) {
        this.description = builder.description;
        this.labels = builder.labels;
        this.resourceGroupId = builder.resourceGroupId;
        this.ruleConfigs = builder.ruleConfigs;
        this.scenes = builder.scenes;
        this.schemaVersion = builder.schemaVersion;
        this.status = builder.status;
        this.tags = builder.tags;
        this.templateName = builder.templateName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AlertRuleTemplateBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return labels
     */
    public String getLabels() {
        return this.labels;
    }

    /**
     * @return resourceGroupId
     */
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    /**
     * @return ruleConfigs
     */
    public String getRuleConfigs() {
        return this.ruleConfigs;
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
     * @return status
     */
    public Integer getStatus() {
        return this.status;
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

    public static final class Builder {
        private String description; 
        private String labels; 
        private String resourceGroupId; 
        private String ruleConfigs; 
        private String scenes; 
        private String schemaVersion; 
        private Integer status; 
        private java.util.List<Tag> tags; 
        private String templateName; 

        private Builder() {
        } 

        private Builder(AlertRuleTemplateBody model) {
            this.description = model.description;
            this.labels = model.labels;
            this.resourceGroupId = model.resourceGroupId;
            this.ruleConfigs = model.ruleConfigs;
            this.scenes = model.scenes;
            this.schemaVersion = model.schemaVersion;
            this.status = model.status;
            this.tags = model.tags;
            this.templateName = model.templateName;
        } 

        /**
         * <p>The template description.</p>
         * 
         * <strong>example:</strong>
         * <p>Alert template for CPU usage consistently exceeding 80%</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>Business-level key-value labels, represented as a JSON object string, such as {&quot;env&quot;:&quot;prod&quot;}. The default value is an empty object. An empty string is equivalent to not passing this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;env&quot;:&quot;prod&quot;}</p>
         */
        public Builder labels(String labels) {
            this.labels = labels;
            return this;
        }

        /**
         * <p>Supported only for custom v2 templates. You can specify a resource group when creating a template, which must be confirmed through pre-authentication. If omitted, it is determined by pre-checks. When updating an existing template, you can only omit this parameter or pass the original resource group. To migrate a resource group, use ChangeResourceGroup. You cannot set or modify the resource group through labels.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-example</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * <p>The rule configuration, represented as a v2 wire JSON object string. The top level must contain datasourceConfig.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;datasourceConfig&quot;:{&quot;type&quot;:&quot;PROMETHEUS&quot;,&quot;regionId&quot;:&quot;cn-hangzhou&quot;},&quot;queryConfig&quot;:{&quot;type&quot;:&quot;PROMQL_QUERY&quot;,&quot;expr&quot;:&quot;up == 0&quot;}}</p>
         */
        public Builder ruleConfigs(String ruleConfigs) {
            this.ruleConfigs = ruleConfigs;
            return this;
        }

        /**
         * <p>Scenario tags, represented as a JSON array string, such as [&quot;Runbook&quot;]. The default value is an empty array. An empty string is equivalent to not passing this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;Runbook&quot;]</p>
         */
        public Builder scenes(String scenes) {
            this.scenes = scenes;
            return this;
        }

        /**
         * <p>The schema version of the template. The default value is v2. v1 is rejected by the backend.</p>
         * 
         * <strong>example:</strong>
         * <p>v2</p>
         */
        public Builder schemaVersion(String schemaVersion) {
            this.schemaVersion = schemaVersion;
            return this;
        }

        /**
         * <p>The enabling status of the template. Valid values:</p>
         * <ul>
         * <li>1: Enabled.</li>
         * <li>0: Disabled.
         * Default value: 1.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder status(Integer status) {
            this.status = status;
            return this;
        }

        /**
         * <p>Supported only for custom v2 templates. If omitted, user tags are not additionally replaced. An empty array clears user tags. A non-empty array replaces the entire set of user tags. If a key has different values in tags and labels, a parameter error is returned. A maximum of 20 tags are allowed. The key and value can be up to 64 characters in length. The key cannot be empty, duplicate, start with an underscore (_), or be acs:rm:rgId. Internal tags and resource group fields are not returned as user tags.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;key&quot;:&quot;env&quot;,&quot;value&quot;:&quot;prod&quot;}]</p>
         */
        public Builder tags(java.util.List<Tag> tags) {
            this.tags = tags;
            return this;
        }

        /**
         * <p>The template name.</p>
         * 
         * <strong>example:</strong>
         * <p>prod-cpu-high-template</p>
         */
        public Builder templateName(String templateName) {
            this.templateName = templateName;
            return this;
        }

        public AlertRuleTemplateBody build() {
            return new AlertRuleTemplateBody(this);
        } 

    } 

}
