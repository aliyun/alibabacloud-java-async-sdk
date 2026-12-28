// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link GenerateClusterScannerWebhookYamlRequest} extends {@link RequestModel}
 *
 * <p>GenerateClusterScannerWebhookYamlRequest</p>
 */
public class GenerateClusterScannerWebhookYamlRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClusterId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String clusterId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WebhookOpen")
    private Integer webhookOpen;

    private GenerateClusterScannerWebhookYamlRequest(Builder builder) {
        super(builder);
        this.clusterId = builder.clusterId;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.webhookOpen = builder.webhookOpen;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GenerateClusterScannerWebhookYamlRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clusterId
     */
    public String getClusterId() {
        return this.clusterId;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return webhookOpen
     */
    public Integer getWebhookOpen() {
        return this.webhookOpen;
    }

    public static final class Builder extends Request.Builder<GenerateClusterScannerWebhookYamlRequest, Builder> {
        private String clusterId; 
        private Long resourceDirectoryAccountId; 
        private Integer webhookOpen; 

        private Builder() {
            super();
        } 

        private Builder(GenerateClusterScannerWebhookYamlRequest request) {
            super(request);
            this.clusterId = request.clusterId;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.webhookOpen = request.webhookOpen;
        } 

        /**
         * <p>The ID of the container cluster.</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeGroupedContainerInstances~~">DescribeGroupedContainerInstances</a> operation to obtain this parameter from the ClusterId field.
         * Note: This parameter only supports the ClusterId of container service ACK clusters. Self-managed Kubernetes clusters or clusters registered by using the GenerateK8sAccessInfo operation are not supported by this operation. You can invoke the DescribeContainerServiceK8sClusters operation to query active ACK clusters.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>c3aaf6c8085f84791882eef200cd2****</p>
         */
        public Builder clusterId(String clusterId) {
            this.putQueryParameter("ClusterId", clusterId);
            this.clusterId = clusterId;
            return this;
        }

        /**
         * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>127608589417****</p>
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        /**
         * <p>Specifies whether the incremental scan switch is enabled. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Disabled.</li>
         * <li><strong>1</strong>: Enabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder webhookOpen(Integer webhookOpen) {
            this.putQueryParameter("WebhookOpen", webhookOpen);
            this.webhookOpen = webhookOpen;
            return this;
        }

        @Override
        public GenerateClusterScannerWebhookYamlRequest build() {
            return new GenerateClusterScannerWebhookYamlRequest(this);
        } 

    } 

}
