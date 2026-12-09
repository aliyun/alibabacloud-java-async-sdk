// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.elasticsearch20170613.models;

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
 * {@link DeleteSnapshotRepoRequest} extends {@link RequestModel}
 *
 * <p>DeleteSnapshotRepoRequest</p>
 */
public class DeleteSnapshotRepoRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("clientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("repoPath")
    @com.aliyun.core.annotation.Validation(required = true)
    private String repoPath;

    private DeleteSnapshotRepoRequest(Builder builder) {
        super(builder);
        this.instanceId = builder.instanceId;
        this.clientToken = builder.clientToken;
        this.repoPath = builder.repoPath;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteSnapshotRepoRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return repoPath
     */
    public String getRepoPath() {
        return this.repoPath;
    }

    public static final class Builder extends Request.Builder<DeleteSnapshotRepoRequest, Builder> {
        private String instanceId; 
        private String clientToken; 
        private String repoPath; 

        private Builder() {
            super();
        } 

        private Builder(DeleteSnapshotRepoRequest request) {
            super(request);
            this.instanceId = request.instanceId;
            this.clientToken = request.clientToken;
            this.repoPath = request.repoPath;
        } 

        /**
         * <p>The instance ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>es-cn-n6w1o1x0w001c****</p>
         */
        public Builder instanceId(String instanceId) {
            this.putPathParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The client token that is used to ensure the idempotence of the request. The client generates the token. The token must be unique across different requests and can be up to 64 ASCII characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>5A2CFF0E-5718-45B5-9D4D-70B3FF****</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("clientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The referenced instance ID. For more information about the parameter, see <a href="https://help.aliyun.com/document_detail/178513.html">ListSnapshotReposByInstanceId</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>es-cn-n6w1rux8i000w****</p>
         */
        public Builder repoPath(String repoPath) {
            this.putQueryParameter("repoPath", repoPath);
            this.repoPath = repoPath;
            return this;
        }

        @Override
        public DeleteSnapshotRepoRequest build() {
            return new DeleteSnapshotRepoRequest(this);
        } 

    } 

}
