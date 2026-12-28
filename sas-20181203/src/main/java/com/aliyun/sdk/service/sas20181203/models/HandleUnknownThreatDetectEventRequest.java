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
 * {@link HandleUnknownThreatDetectEventRequest} extends {@link RequestModel}
 *
 * <p>HandleUnknownThreatDetectEventRequest</p>
 */
public class HandleUnknownThreatDetectEventRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EventIdList")
    private java.util.List<String> eventIdList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("HandleRemark")
    @com.aliyun.core.annotation.Validation(maxLength = 100)
    private String handleRemark;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Status")
    private Integer status;

    private HandleUnknownThreatDetectEventRequest(Builder builder) {
        super(builder);
        this.eventIdList = builder.eventIdList;
        this.handleRemark = builder.handleRemark;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static HandleUnknownThreatDetectEventRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return eventIdList
     */
    public java.util.List<String> getEventIdList() {
        return this.eventIdList;
    }

    /**
     * @return handleRemark
     */
    public String getHandleRemark() {
        return this.handleRemark;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return status
     */
    public Integer getStatus() {
        return this.status;
    }

    public static final class Builder extends Request.Builder<HandleUnknownThreatDetectEventRequest, Builder> {
        private java.util.List<String> eventIdList; 
        private String handleRemark; 
        private Long resourceDirectoryAccountId; 
        private Integer status; 

        private Builder() {
            super();
        } 

        private Builder(HandleUnknownThreatDetectEventRequest request) {
            super(request);
            this.eventIdList = request.eventIdList;
            this.handleRemark = request.handleRemark;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.status = request.status;
        } 

        /**
         * <p>The list of event IDs.</p>
         */
        public Builder eventIdList(java.util.List<String> eventIdList) {
            this.putQueryParameter("EventIdList", eventIdList);
            this.eventIdList = eventIdList;
            return this;
        }

        /**
         * <p>The handling remark.</p>
         * 
         * <strong>example:</strong>
         * <p>Confirmed</p>
         */
        public Builder handleRemark(String handleRemark) {
            this.putQueryParameter("HandleRemark", handleRemark);
            this.handleRemark = handleRemark;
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
         * <p>The event handling status. Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: Unhandled.</li>
         * <li><strong>2</strong>: Blocked.</li>
         * <li><strong>3</strong>: Ignored.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder status(Integer status) {
            this.putQueryParameter("Status", status);
            this.status = status;
            return this;
        }

        @Override
        public HandleUnknownThreatDetectEventRequest build() {
            return new HandleUnknownThreatDetectEventRequest(this);
        } 

    } 

}
