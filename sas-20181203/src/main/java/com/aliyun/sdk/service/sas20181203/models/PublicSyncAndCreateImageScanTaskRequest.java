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
 * {@link PublicSyncAndCreateImageScanTaskRequest} extends {@link RequestModel}
 *
 * <p>PublicSyncAndCreateImageScanTaskRequest</p>
 */
public class PublicSyncAndCreateImageScanTaskRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Images")
    @com.aliyun.core.annotation.Validation(required = true)
    private String images;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceIp")
    private String sourceIp;

    private PublicSyncAndCreateImageScanTaskRequest(Builder builder) {
        super(builder);
        this.images = builder.images;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.sourceIp = builder.sourceIp;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static PublicSyncAndCreateImageScanTaskRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return images
     */
    public String getImages() {
        return this.images;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return sourceIp
     */
    public String getSourceIp() {
        return this.sourceIp;
    }

    public static final class Builder extends Request.Builder<PublicSyncAndCreateImageScanTaskRequest, Builder> {
        private String images; 
        private Long resourceDirectoryAccountId; 
        private String sourceIp; 

        private Builder() {
            super();
        } 

        private Builder(PublicSyncAndCreateImageScanTaskRequest request) {
            super(request);
            this.images = request.images;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.sourceIp = request.sourceIp;
        } 

        /**
         * <p>The information about the image to be imported to the asset center. This parameter is in JSON format and contains the following fields:</p>
         * <ul>
         * <li><strong>RegistryType</strong>: The type of the image repository. Valid values:<ul>
         * <li>acr: ACR Enterprise Edition</li>
         * <li>defaultAcr: default ACR</li>
         * <li>acrInner: internal ACR</li>
         * <li>harbor: Harbor</li>
         * <li>quay: Quay</li>
         * <li>gitlab: GitLab</li>
         * <li>dockerhub: Docker Hub</li>
         * </ul>
         * </li>
         * <li><strong>RepoId</strong>: The ID of the image repository.</li>
         * <li><strong>InstanceId</strong>: The ID of the ACR image repository instance, which is the ID of the ACR Enterprise instance (in the cri-xxx format). The server uses this ID to invoke the ACR Enterprise Edition GetRepository operation to verify the image repository. If the verification failed, IllegalParameter (HTTP 400, error code -101) is returned. Numeric IDs of other image repository types cannot pass this verification.</li>
         * <li><strong>RepoNamespace</strong>: The namespace of the image repository.</li>
         * <li><strong>RegionId</strong>: The region ID of the image.</li>
         * <li><strong>RepoName</strong>: The name of the image repository.</li>
         * <li><strong>Digest</strong>: The summary of the image.</li>
         * <li><strong>Tag</strong>: The label of the image.</li>
         * <li><strong>CreateTime</strong>: The UNIX timestamp when the image was created. Unit: milliseconds.</li>
         * <li><strong>UpdateTime</strong>: The UNIX timestamp when the image was updated. Unit: milliseconds.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;registryType&quot;:&quot;acr&quot;,&quot;repoId&quot;:&quot;crr-red9kgqqi0fh75d5&quot;,&quot;instanceId&quot;:&quot;cri-1x2qtjd75ofqvfa8&quot;,&quot;repoNamespace&quot;:&quot;1125&quot;,&quot;regionId&quot;:&quot;cn-hangzhou&quot;,&quot;repoName&quot;:&quot;script1&quot;,&quot;digest&quot;:&quot;b1064a5007786b6f82a50772858e8156bc1e5fbddb7dd20af6922761ad197fe4&quot;,&quot;tag&quot;:&quot;v0113-ver2&quot;,&quot;createTime&quot;:1641267666666,&quot;updateTime&quot;:1641267909090}]</p>
         */
        public Builder images(String images) {
            this.putQueryParameter("Images", images);
            this.images = images;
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
         * <p>The IP address of the access source.</p>
         * 
         * <strong>example:</strong>
         * <p>1.2.X.X</p>
         */
        public Builder sourceIp(String sourceIp) {
            this.putQueryParameter("SourceIp", sourceIp);
            this.sourceIp = sourceIp;
            return this;
        }

        @Override
        public PublicSyncAndCreateImageScanTaskRequest build() {
            return new PublicSyncAndCreateImageScanTaskRequest(this);
        } 

    } 

}
