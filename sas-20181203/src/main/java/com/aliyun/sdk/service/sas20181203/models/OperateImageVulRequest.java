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
 * {@link OperateImageVulRequest} extends {@link RequestModel}
 *
 * <p>OperateImageVulRequest</p>
 */
public class OperateImageVulRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Info")
    private String info;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OperateType")
    private String operateType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Type")
    private String type;

    private OperateImageVulRequest(Builder builder) {
        super(builder);
        this.info = builder.info;
        this.operateType = builder.operateType;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static OperateImageVulRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return info
     */
    public String getInfo() {
        return this.info;
    }

    /**
     * @return operateType
     */
    public String getOperateType() {
        return this.operateType;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder extends Request.Builder<OperateImageVulRequest, Builder> {
        private String info; 
        private String operateType; 
        private Long resourceDirectoryAccountId; 
        private String type; 

        private Builder() {
            super();
        } 

        private Builder(OperateImageVulRequest request) {
            super(request);
            this.info = request.info;
            this.operateType = request.operateType;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.type = request.type;
        } 

        /**
         * <p>The information about the vulnerabilities to be processed. This parameter is in JSON format and contains the following fields:</p>
         * <ul>
         * <li>namespace: the image namespace.</li>
         * <li>repoName: the name of the ACR image repository.</li>
         * <li>regionId: the region ID.</li>
         * <li>instanceId: the ID of the ACR instance.</li>
         * <li>repoId: the ID of the repository.</li>
         * <li>tag: the original tag of the image.</li>
         * <li>digest: the digest of the image.</li>
         * <li>newTag: the tag of the image after it is fixed.</li>
         * <li>uuid: the UUID of the image.</li>
         * <li>ids: the list of primary key IDs of the vulnerabilities.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;namespace&quot;:&quot;cloud_oa****&quot;,&quot;repoName&quot;:&quot;hybirdc****&quot;,&quot;regionId&quot;:&quot;cn-shanghai&quot;,&quot;instanceId&quot;:&quot;cri-rv4nvbv8iju4****&quot;,&quot;repoId&quot;:&quot;crr-2q7302qrofxg****&quot;,&quot;tag&quot;:&quot;hybird-cloud-web_fix_167115945****&quot;,&quot;digest&quot;:&quot;e1a4fd25884ca2ef8840bb252c9926e4f549df9e046500dd93539b2d458c****&quot;,&quot;newTag&quot;:&quot;hybird-cloud-web_fix_167115996****&quot;,&quot;uuid&quot;:&quot;4ad91dd8c0c02de6574fa98085d0****&quot;,&quot;ids&quot;:[197540864,197540865,197540869]}]</p>
         */
        public Builder info(String info) {
            this.putQueryParameter("Info", info);
            this.info = info;
            return this;
        }

        /**
         * <p>The operation type. Set the value to vul_fix.</p>
         * 
         * <strong>example:</strong>
         * <p>vul_fix</p>
         */
        public Builder operateType(String operateType) {
            this.putQueryParameter("OperateType", operateType);
            this.operateType = operateType;
            return this;
        }

        /**
         * <p>The ID of the member accounts in the resource folder (Alibaba Cloud accounts).</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain the value of this parameter.</p>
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
         * <p>The vulnerability type. Set the value to cve.</p>
         * 
         * <strong>example:</strong>
         * <p>cve</p>
         */
        public Builder type(String type) {
            this.putQueryParameter("Type", type);
            this.type = type;
            return this;
        }

        @Override
        public OperateImageVulRequest build() {
            return new OperateImageVulRequest(this);
        } 

    } 

}
