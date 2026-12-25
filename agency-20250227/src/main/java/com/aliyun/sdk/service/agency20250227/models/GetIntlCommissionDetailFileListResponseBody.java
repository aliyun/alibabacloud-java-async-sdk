// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agency20250227.models;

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
 * {@link GetIntlCommissionDetailFileListResponseBody} extends {@link TeaModel}
 *
 * <p>GetIntlCommissionDetailFileListResponseBody</p>
 */
public class GetIntlCommissionDetailFileListResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private GetIntlCommissionDetailFileListResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetIntlCommissionDetailFileListResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String code; 
        private Data data; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetIntlCommissionDetailFileListResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The message.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>RequestId</p>
         * 
         * <strong>example:</strong>
         * <p>2103a30617045934095083027d88c5</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the call is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetIntlCommissionDetailFileListResponseBody build() {
            return new GetIntlCommissionDetailFileListResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetIntlCommissionDetailFileListResponseBody} extends {@link TeaModel}
     *
     * <p>GetIntlCommissionDetailFileListResponseBody</p>
     */
    public static class FileList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BucketSyncStatus")
        private String bucketSyncStatus;

        @com.aliyun.core.annotation.NameInMap("CommissionPolicyName")
        private String commissionPolicyName;

        @com.aliyun.core.annotation.NameInMap("FileName")
        private String fileName;

        private FileList(Builder builder) {
            this.bucketSyncStatus = builder.bucketSyncStatus;
            this.commissionPolicyName = builder.commissionPolicyName;
            this.fileName = builder.fileName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FileList create() {
            return builder().build();
        }

        /**
         * @return bucketSyncStatus
         */
        public String getBucketSyncStatus() {
            return this.bucketSyncStatus;
        }

        /**
         * @return commissionPolicyName
         */
        public String getCommissionPolicyName() {
            return this.commissionPolicyName;
        }

        /**
         * @return fileName
         */
        public String getFileName() {
            return this.fileName;
        }

        public static final class Builder {
            private String bucketSyncStatus; 
            private String commissionPolicyName; 
            private String fileName; 

            private Builder() {
            } 

            private Builder(FileList model) {
                this.bucketSyncStatus = model.bucketSyncStatus;
                this.commissionPolicyName = model.commissionPolicyName;
                this.fileName = model.fileName;
            } 

            /**
             * <p>The push status of the OSS file. Valid values: Initialized, Processing, Succeeded, and Failed.</p>
             * 
             * <strong>example:</strong>
             * <p>PROCESSING</p>
             */
            public Builder bucketSyncStatus(String bucketSyncStatus) {
                this.bucketSyncStatus = bucketSyncStatus;
                return this;
            }

            /**
             * <p>The name of the policy.</p>
             * 
             * <strong>example:</strong>
             * <p>202606_FY27_TEST</p>
             */
            public Builder commissionPolicyName(String commissionPolicyName) {
                this.commissionPolicyName = commissionPolicyName;
                return this;
            }

            /**
             * <p>The name of the file.</p>
             * 
             * <strong>example:</strong>
             * <p>202606_FY27_TEST_4397912340.xlsx</p>
             */
            public Builder fileName(String fileName) {
                this.fileName = fileName;
                return this;
            }

            public FileList build() {
                return new FileList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetIntlCommissionDetailFileListResponseBody} extends {@link TeaModel}
     *
     * <p>GetIntlCommissionDetailFileListResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BillMonth")
        private String billMonth;

        @com.aliyun.core.annotation.NameInMap("FileList")
        private java.util.List<FileList> fileList;

        @com.aliyun.core.annotation.NameInMap("PartnerUid")
        private String partnerUid;

        private Data(Builder builder) {
            this.billMonth = builder.billMonth;
            this.fileList = builder.fileList;
            this.partnerUid = builder.partnerUid;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return billMonth
         */
        public String getBillMonth() {
            return this.billMonth;
        }

        /**
         * @return fileList
         */
        public java.util.List<FileList> getFileList() {
            return this.fileList;
        }

        /**
         * @return partnerUid
         */
        public String getPartnerUid() {
            return this.partnerUid;
        }

        public static final class Builder {
            private String billMonth; 
            private java.util.List<FileList> fileList; 
            private String partnerUid; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.billMonth = model.billMonth;
                this.fileList = model.fileList;
                this.partnerUid = model.partnerUid;
            } 

            /**
             * <p>The billing month.</p>
             * 
             * <strong>example:</strong>
             * <p>202502</p>
             */
            public Builder billMonth(String billMonth) {
                this.billMonth = billMonth;
                return this;
            }

            /**
             * <p>The file list object.</p>
             */
            public Builder fileList(java.util.List<FileList> fileList) {
                this.fileList = fileList;
                return this;
            }

            /**
             * <p>The UID of the partner.</p>
             * 
             * <strong>example:</strong>
             * <p>1112332432</p>
             */
            public Builder partnerUid(String partnerUid) {
                this.partnerUid = partnerUid;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
