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
 * {@link ImportAlertRulesRequest} extends {@link RequestModel}
 *
 * <p>ImportAlertRulesRequest</p>
 */
public class ImportAlertRulesRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    private String body;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("format")
    private String format;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("importMode")
    private String importMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ruleConfig")
    private String ruleConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private ImportAlertRulesRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.body = builder.body;
        this.format = builder.format;
        this.importMode = builder.importMode;
        this.ruleConfig = builder.ruleConfig;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ImportAlertRulesRequest create() {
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
     * @return body
     */
    public String getBody() {
        return this.body;
    }

    /**
     * @return format
     */
    public String getFormat() {
        return this.format;
    }

    /**
     * @return importMode
     */
    public String getImportMode() {
        return this.importMode;
    }

    /**
     * @return ruleConfig
     */
    public String getRuleConfig() {
        return this.ruleConfig;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder extends Request.Builder<ImportAlertRulesRequest, Builder> {
        private String regionId; 
        private String body; 
        private String format; 
        private String importMode; 
        private String ruleConfig; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(ImportAlertRulesRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.body = request.body;
            this.format = request.format;
            this.importMode = request.importMode;
            this.ruleConfig = request.ruleConfig;
            this.workspace = request.workspace;
        } 

        /**
         * <p>This parameter is required.</p>
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The text of the alert rules to be imported. When format is set to json, pass the JSON array text of rules in the CloudMonitor 2.0 export format. When format is set to prometheusYaml, pass the PrometheusRule YAML text to import the alert rules within it.</p>
         * 
         * <strong>example:</strong>
         * <p>metadata:
         *   name: test-rule-set
         * spec:
         *   groups:
         *     - name: node-alerts
         *       interval: 2m
         *       rules:
         *         - alert: HighCpuUsage
         *           expr: node_cpu_usage &gt; 90
         *           for: 5m
         *           labels:
         *             severity: critical</p>
         */
        public Builder body(String body) {
            this.putBodyParameter("body", body);
            this.body = body;
            return this;
        }

        /**
         * <p>The format of the import rules text. json indicates a CloudMonitor 2.0 rule JSON array, and prometheusYaml indicates PrometheusRule YAML. Default value: json.</p>
         * 
         * <strong>example:</strong>
         * <p>prometheusYaml</p>
         */
        public Builder format(String format) {
            this.putQueryParameter("format", format);
            this.format = format;
            return this;
        }

        /**
         * <p>The processing method for alert rules with the same name in the destination workspace. The default value append creates new rules and allows duplicate names. When sync is used, a new rule is created if no rule with the same name exists. If only one rule with the same name exists, it is overwritten and the original notification configuration is retained. If multiple rules with the same name exist, the import is skipped and a prompt is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>append</p>
         */
        public Builder importMode(String importMode) {
            this.putQueryParameter("importMode", importMode);
            this.importMode = importMode;
            return this;
        }

        /**
         * <p>The common configuration JSON text used only when format is set to prometheusYaml. All imported rules share this configuration. datasource specifies the Prometheus data source, where type is PROMETHEUS_DS and instanceId is the instance ID. bizSource specifies the business source of the rules.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;datasource&quot;:{&quot;type&quot;:&quot;PROMETHEUS_DS&quot;,&quot;instanceId&quot;:&quot;prom-demo&quot;,&quot;regionId&quot;:&quot;cn-hangzhou&quot;},&quot;bizSource&quot;:&quot;managed_service_for_prometheus&quot;}</p>
         */
        public Builder ruleConfig(String ruleConfig) {
            this.putQueryParameter("ruleConfig", ruleConfig);
            this.ruleConfig = ruleConfig;
            return this;
        }

        /**
         * <p>The identifier of the destination workspace. If omitted, the default workspace of the current account in the requested region is used.</p>
         * 
         * <strong>example:</strong>
         * <p>default-cms-1234567890123456-cn-hangzhou</p>
         */
        public Builder workspace(String workspace) {
            this.putQueryParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public ImportAlertRulesRequest build() {
            return new ImportAlertRulesRequest(this);
        } 

    } 

}
