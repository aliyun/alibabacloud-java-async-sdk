// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hbr20170908.models;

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
 * {@link GetSnapshotErrorFileDownloadLinkRequest} extends {@link RequestModel}
 *
 * <p>GetSnapshotErrorFileDownloadLinkRequest</p>
 */
public class GetSnapshotErrorFileDownloadLinkRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientId")
    private String clientId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ErrorFile")
    private String errorFile;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Token")
    private String token;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("VaultId")
    private String vaultId;

    private GetSnapshotErrorFileDownloadLinkRequest(Builder builder) {
        super(builder);
        this.clientId = builder.clientId;
        this.errorFile = builder.errorFile;
        this.token = builder.token;
        this.vaultId = builder.vaultId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetSnapshotErrorFileDownloadLinkRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clientId
     */
    public String getClientId() {
        return this.clientId;
    }

    /**
     * @return errorFile
     */
    public String getErrorFile() {
        return this.errorFile;
    }

    /**
     * @return token
     */
    public String getToken() {
        return this.token;
    }

    /**
     * @return vaultId
     */
    public String getVaultId() {
        return this.vaultId;
    }

    public static final class Builder extends Request.Builder<GetSnapshotErrorFileDownloadLinkRequest, Builder> {
        private String clientId; 
        private String errorFile; 
        private String token; 
        private String vaultId; 

        private Builder() {
            super();
        } 

        private Builder(GetSnapshotErrorFileDownloadLinkRequest request) {
            super(request);
            this.clientId = request.clientId;
            this.errorFile = request.errorFile;
            this.token = request.token;
            this.vaultId = request.vaultId;
        } 

        /**
         * <p>The ID of the backup client. Optional.</p>
         * 
         * <strong>example:</strong>
         * <p>c-000***o48</p>
         */
        public Builder clientId(String clientId) {
            this.putQueryParameter("ClientId", clientId);
            this.clientId = clientId;
            return this;
        }

        /**
         * <p>The file that records backup failure information, including information about partially completed backups. Set the value to the ErrorFile field returned by operations such as ListSnapshots. The value is typically the backup job ID with a .csv suffix. Temporary report files that start with temp/ are also supported.</p>
         * 
         * <strong>example:</strong>
         * <p>job-000***gb6_0.csv</p>
         */
        public Builder errorFile(String errorFile) {
            this.putQueryParameter("ErrorFile", errorFile);
            this.errorFile = errorFile;
            return this;
        }

        /**
         * <p><strong>[Deprecated]</strong> Do not specify this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>Deprecated</p>
         */
        public Builder token(String token) {
            this.putQueryParameter("Token", token);
            this.token = token;
            return this;
        }

        /**
         * <p>The ID of the backup vault. Optional.</p>
         * 
         * <strong>example:</strong>
         * <p>v-000***jtz</p>
         */
        public Builder vaultId(String vaultId) {
            this.putQueryParameter("VaultId", vaultId);
            this.vaultId = vaultId;
            return this;
        }

        @Override
        public GetSnapshotErrorFileDownloadLinkRequest build() {
            return new GetSnapshotErrorFileDownloadLinkRequest(this);
        } 

    } 

}
