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
 * {@link SetRegistryScanDayNumRequest} extends {@link RequestModel}
 *
 * <p>SetRegistryScanDayNumRequest</p>
 */
public class SetRegistryScanDayNumRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ScanDayNum")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer scanDayNum;

    private SetRegistryScanDayNumRequest(Builder builder) {
        super(builder);
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.scanDayNum = builder.scanDayNum;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SetRegistryScanDayNumRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return scanDayNum
     */
    public Integer getScanDayNum() {
        return this.scanDayNum;
    }

    public static final class Builder extends Request.Builder<SetRegistryScanDayNumRequest, Builder> {
        private Long resourceDirectoryAccountId; 
        private Integer scanDayNum; 

        private Builder() {
            super();
        } 

        private Builder(SetRegistryScanDayNumRequest request) {
            super(request);
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.scanDayNum = request.scanDayNum;
        } 

        /**
         * <p>The ID of the resource folder member accounts (Alibaba Cloud account).</p>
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
         * <p>Specifies the number of days for the image scan scope.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder scanDayNum(Integer scanDayNum) {
            this.putQueryParameter("ScanDayNum", scanDayNum);
            this.scanDayNum = scanDayNum;
            return this;
        }

        @Override
        public SetRegistryScanDayNumRequest build() {
            return new SetRegistryScanDayNumRequest(this);
        } 

    } 

}
