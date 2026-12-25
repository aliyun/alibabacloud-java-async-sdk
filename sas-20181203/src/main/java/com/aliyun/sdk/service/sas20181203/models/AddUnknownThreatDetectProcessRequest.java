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
 * {@link AddUnknownThreatDetectProcessRequest} extends {@link RequestModel}
 *
 * <p>AddUnknownThreatDetectProcessRequest</p>
 */
public class AddUnknownThreatDetectProcessRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EventIdList")
    private java.util.List<Long> eventIdList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("HandleRemark")
    @com.aliyun.core.annotation.Validation(maxLength = 100)
    private String handleRemark;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProcessList")
    private java.util.List<ProcessList> processList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UuidList")
    private java.util.List<String> uuidList;

    private AddUnknownThreatDetectProcessRequest(Builder builder) {
        super(builder);
        this.eventIdList = builder.eventIdList;
        this.handleRemark = builder.handleRemark;
        this.processList = builder.processList;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.uuidList = builder.uuidList;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AddUnknownThreatDetectProcessRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return eventIdList
     */
    public java.util.List<Long> getEventIdList() {
        return this.eventIdList;
    }

    /**
     * @return handleRemark
     */
    public String getHandleRemark() {
        return this.handleRemark;
    }

    /**
     * @return processList
     */
    public java.util.List<ProcessList> getProcessList() {
        return this.processList;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return uuidList
     */
    public java.util.List<String> getUuidList() {
        return this.uuidList;
    }

    public static final class Builder extends Request.Builder<AddUnknownThreatDetectProcessRequest, Builder> {
        private java.util.List<Long> eventIdList; 
        private String handleRemark; 
        private java.util.List<ProcessList> processList; 
        private Long resourceDirectoryAccountId; 
        private java.util.List<String> uuidList; 

        private Builder() {
            super();
        } 

        private Builder(AddUnknownThreatDetectProcessRequest request) {
            super(request);
            this.eventIdList = request.eventIdList;
            this.handleRemark = request.handleRemark;
            this.processList = request.processList;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.uuidList = request.uuidList;
        } 

        /**
         * <p>The list of specified event IDs.</p>
         */
        public Builder eventIdList(java.util.List<Long> eventIdList) {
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
         * <p>The process list.</p>
         */
        public Builder processList(java.util.List<ProcessList> processList) {
            this.putQueryParameter("ProcessList", processList);
            this.processList = processList;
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
         * <p>The list of UUIDs of the assets to which the process is to be added.</p>
         */
        public Builder uuidList(java.util.List<String> uuidList) {
            this.putQueryParameter("UuidList", uuidList);
            this.uuidList = uuidList;
            return this;
        }

        @Override
        public AddUnknownThreatDetectProcessRequest build() {
            return new AddUnknownThreatDetectProcessRequest(this);
        } 

    } 

    /**
     * 
     * {@link AddUnknownThreatDetectProcessRequest} extends {@link TeaModel}
     *
     * <p>AddUnknownThreatDetectProcessRequest</p>
     */
    public static class ProcessList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Md5")
        private String md5;

        @com.aliyun.core.annotation.NameInMap("ProcessPath")
        private String processPath;

        @com.aliyun.core.annotation.NameInMap("Remark")
        private String remark;

        @com.aliyun.core.annotation.NameInMap("Sha256")
        private String sha256;

        private ProcessList(Builder builder) {
            this.md5 = builder.md5;
            this.processPath = builder.processPath;
            this.remark = builder.remark;
            this.sha256 = builder.sha256;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ProcessList create() {
            return builder().build();
        }

        /**
         * @return md5
         */
        public String getMd5() {
            return this.md5;
        }

        /**
         * @return processPath
         */
        public String getProcessPath() {
            return this.processPath;
        }

        /**
         * @return remark
         */
        public String getRemark() {
            return this.remark;
        }

        /**
         * @return sha256
         */
        public String getSha256() {
            return this.sha256;
        }

        public static final class Builder {
            private String md5; 
            private String processPath; 
            private String remark; 
            private String sha256; 

            private Builder() {
            } 

            private Builder(ProcessList model) {
                this.md5 = model.md5;
                this.processPath = model.processPath;
                this.remark = model.remark;
                this.sha256 = model.sha256;
            } 

            /**
             * <p>The MD5 hash of the process.</p>
             * 
             * <strong>example:</strong>
             * <p>e59b63ae983377f131ab20ec0d******</p>
             */
            public Builder md5(String md5) {
                this.md5 = md5;
                return this;
            }

            /**
             * <p>The process path.</p>
             * 
             * <strong>example:</strong>
             * <p>/bin/rm</p>
             */
            public Builder processPath(String processPath) {
                this.processPath = processPath;
                return this;
            }

            /**
             * <p>The remark.</p>
             * 
             * <strong>example:</strong>
             * <p>1330</p>
             */
            public Builder remark(String remark) {
                this.remark = remark;
                return this;
            }

            /**
             * <p>The SHA-256 hash of the process.</p>
             * 
             * <strong>example:</strong>
             * <p>f204693a7d2ce99d6c4434e550d985ee1c7be7cb5dd9a76094369af0d2******</p>
             */
            public Builder sha256(String sha256) {
                this.sha256 = sha256;
                return this;
            }

            public ProcessList build() {
                return new ProcessList(this);
            } 

        } 

    }
}
