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
 * {@link IgnoreIdcProbeScanResultRequest} extends {@link RequestModel}
 *
 * <p>IgnoreIdcProbeScanResultRequest</p>
 */
public class IgnoreIdcProbeScanResultRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IgnoreAction")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer ignoreAction;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ScanResultIds")
    @com.aliyun.core.annotation.Validation(required = true)
    private String scanResultIds;

    private IgnoreIdcProbeScanResultRequest(Builder builder) {
        super(builder);
        this.ignoreAction = builder.ignoreAction;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.scanResultIds = builder.scanResultIds;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static IgnoreIdcProbeScanResultRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return ignoreAction
     */
    public Integer getIgnoreAction() {
        return this.ignoreAction;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return scanResultIds
     */
    public String getScanResultIds() {
        return this.scanResultIds;
    }

    public static final class Builder extends Request.Builder<IgnoreIdcProbeScanResultRequest, Builder> {
        private Integer ignoreAction; 
        private Long resourceDirectoryAccountId; 
        private String scanResultIds; 

        private Builder() {
            super();
        } 

        private Builder(IgnoreIdcProbeScanResultRequest request) {
            super(request);
            this.ignoreAction = request.ignoreAction;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.scanResultIds = request.scanResultIds;
        } 

        /**
         * <p>Specifies the operation to perform. Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: Whitelist.</li>
         * <li><strong>2</strong>: Ignore.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder ignoreAction(Integer ignoreAction) {
            this.putQueryParameter("IgnoreAction", ignoreAction);
            this.ignoreAction = ignoreAction;
            return this;
        }

        /**
         * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
         * <blockquote>
         * <p>Invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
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
         * <p>The IDs of the scan results. Separate multiple IDs with commas (,).</p>
         * <blockquote>
         * <p>Call the <a href="~~DescribeIdcProbeScanResultList~~">DescribeIdcProbeScanResultList</a> operation to obtain this parameter.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>332098932,332098964,332098963</p>
         */
        public Builder scanResultIds(String scanResultIds) {
            this.putQueryParameter("ScanResultIds", scanResultIds);
            this.scanResultIds = scanResultIds;
            return this;
        }

        @Override
        public IgnoreIdcProbeScanResultRequest build() {
            return new IgnoreIdcProbeScanResultRequest(this);
        } 

    } 

}
