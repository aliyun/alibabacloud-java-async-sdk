// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dm20151123.models;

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
 * {@link ListValidateFileResponseBody} extends {@link TeaModel}
 *
 * <p>ListValidateFileResponseBody</p>
 */
public class ListValidateFileResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Files")
    private java.util.List<Files> files;

    @com.aliyun.core.annotation.NameInMap("HasNext")
    private Boolean hasNext;

    @com.aliyun.core.annotation.NameInMap("Page")
    private Integer page;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalPages")
    private Integer totalPages;

    @com.aliyun.core.annotation.NameInMap("TotalSize")
    private Integer totalSize;

    private ListValidateFileResponseBody(Builder builder) {
        this.files = builder.files;
        this.hasNext = builder.hasNext;
        this.page = builder.page;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.totalPages = builder.totalPages;
        this.totalSize = builder.totalSize;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListValidateFileResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return files
     */
    public java.util.List<Files> getFiles() {
        return this.files;
    }

    /**
     * @return hasNext
     */
    public Boolean getHasNext() {
        return this.hasNext;
    }

    /**
     * @return page
     */
    public Integer getPage() {
        return this.page;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalPages
     */
    public Integer getTotalPages() {
        return this.totalPages;
    }

    /**
     * @return totalSize
     */
    public Integer getTotalSize() {
        return this.totalSize;
    }

    public static final class Builder {
        private java.util.List<Files> files; 
        private Boolean hasNext; 
        private Integer page; 
        private Integer pageSize; 
        private String requestId; 
        private Integer totalPages; 
        private Integer totalSize; 

        private Builder() {
        } 

        private Builder(ListValidateFileResponseBody model) {
            this.files = model.files;
            this.hasNext = model.hasNext;
            this.page = model.page;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.totalPages = model.totalPages;
            this.totalSize = model.totalSize;
        } 

        /**
         * <p>The list of files.</p>
         */
        public Builder files(java.util.List<Files> files) {
            this.files = files;
            return this;
        }

        /**
         * <p>Indicates whether a next page of data exists.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder hasNext(Boolean hasNext) {
            this.hasNext = hasNext;
            return this;
        }

        /**
         * <p>The page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder page(Integer page) {
            this.page = page;
            return this;
        }

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>10A1AD70-E48E-476D-98D9-39BD92193837</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of pages.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder totalPages(Integer totalPages) {
            this.totalPages = totalPages;
            return this;
        }

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder totalSize(Integer totalSize) {
            this.totalSize = totalSize;
            return this;
        }

        public ListValidateFileResponseBody build() {
            return new ListValidateFileResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListValidateFileResponseBody} extends {@link TeaModel}
     *
     * <p>ListValidateFileResponseBody</p>
     */
    public static class Files extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CatchAllNum")
        private String catchAllNum;

        @com.aliyun.core.annotation.NameInMap("CompleteTime")
        private String completeTime;

        @com.aliyun.core.annotation.NameInMap("DoNotMailNum")
        private String doNotMailNum;

        @com.aliyun.core.annotation.NameInMap("FileId")
        private String fileId;

        @com.aliyun.core.annotation.NameInMap("FileName")
        private String fileName;

        @com.aliyun.core.annotation.NameInMap("InvalidNum")
        private String invalidNum;

        @com.aliyun.core.annotation.NameInMap("IsDownloadable")
        private Boolean isDownloadable;

        @com.aliyun.core.annotation.NameInMap("Percentage")
        private String percentage;

        @com.aliyun.core.annotation.NameInMap("ProcessedNum")
        private String processedNum;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("TotalNum")
        private String totalNum;

        @com.aliyun.core.annotation.NameInMap("UnknownNum")
        private String unknownNum;

        @com.aliyun.core.annotation.NameInMap("UploadTime")
        private String uploadTime;

        @com.aliyun.core.annotation.NameInMap("ValidNum")
        private String validNum;

        private Files(Builder builder) {
            this.catchAllNum = builder.catchAllNum;
            this.completeTime = builder.completeTime;
            this.doNotMailNum = builder.doNotMailNum;
            this.fileId = builder.fileId;
            this.fileName = builder.fileName;
            this.invalidNum = builder.invalidNum;
            this.isDownloadable = builder.isDownloadable;
            this.percentage = builder.percentage;
            this.processedNum = builder.processedNum;
            this.status = builder.status;
            this.totalNum = builder.totalNum;
            this.unknownNum = builder.unknownNum;
            this.uploadTime = builder.uploadTime;
            this.validNum = builder.validNum;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Files create() {
            return builder().build();
        }

        /**
         * @return catchAllNum
         */
        public String getCatchAllNum() {
            return this.catchAllNum;
        }

        /**
         * @return completeTime
         */
        public String getCompleteTime() {
            return this.completeTime;
        }

        /**
         * @return doNotMailNum
         */
        public String getDoNotMailNum() {
            return this.doNotMailNum;
        }

        /**
         * @return fileId
         */
        public String getFileId() {
            return this.fileId;
        }

        /**
         * @return fileName
         */
        public String getFileName() {
            return this.fileName;
        }

        /**
         * @return invalidNum
         */
        public String getInvalidNum() {
            return this.invalidNum;
        }

        /**
         * @return isDownloadable
         */
        public Boolean getIsDownloadable() {
            return this.isDownloadable;
        }

        /**
         * @return percentage
         */
        public String getPercentage() {
            return this.percentage;
        }

        /**
         * @return processedNum
         */
        public String getProcessedNum() {
            return this.processedNum;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return totalNum
         */
        public String getTotalNum() {
            return this.totalNum;
        }

        /**
         * @return unknownNum
         */
        public String getUnknownNum() {
            return this.unknownNum;
        }

        /**
         * @return uploadTime
         */
        public String getUploadTime() {
            return this.uploadTime;
        }

        /**
         * @return validNum
         */
        public String getValidNum() {
            return this.validNum;
        }

        public static final class Builder {
            private String catchAllNum; 
            private String completeTime; 
            private String doNotMailNum; 
            private String fileId; 
            private String fileName; 
            private String invalidNum; 
            private Boolean isDownloadable; 
            private String percentage; 
            private String processedNum; 
            private String status; 
            private String totalNum; 
            private String unknownNum; 
            private String uploadTime; 
            private String validNum; 

            private Builder() {
            } 

            private Builder(Files model) {
                this.catchAllNum = model.catchAllNum;
                this.completeTime = model.completeTime;
                this.doNotMailNum = model.doNotMailNum;
                this.fileId = model.fileId;
                this.fileName = model.fileName;
                this.invalidNum = model.invalidNum;
                this.isDownloadable = model.isDownloadable;
                this.percentage = model.percentage;
                this.processedNum = model.processedNum;
                this.status = model.status;
                this.totalNum = model.totalNum;
                this.unknownNum = model.unknownNum;
                this.uploadTime = model.uploadTime;
                this.validNum = model.validNum;
            } 

            /**
             * <p>The number of addresses with the validation result &quot;CatchAll&quot;.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder catchAllNum(String catchAllNum) {
                this.catchAllNum = catchAllNum;
                return this;
            }

            /**
             * <p>The time when the task was completed.</p>
             * 
             * <strong>example:</strong>
             * <p>2000-01-01T00:00:00Z</p>
             */
            public Builder completeTime(String completeTime) {
                this.completeTime = completeTime;
                return this;
            }

            /**
             * <p>The number of addresses with the validation result &quot;DoNotMail&quot;.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder doNotMailNum(String doNotMailNum) {
                this.doNotMailNum = doNotMailNum;
                return this;
            }

            /**
             * <p>The file ID.</p>
             * 
             * <strong>example:</strong>
             * <p>29c8d740-6a15-4e93-b057-f1025a7c9d36</p>
             */
            public Builder fileId(String fileId) {
                this.fileId = fileId;
                return this;
            }

            /**
             * <p>The file name.</p>
             * 
             * <strong>example:</strong>
             * <p>test.csv</p>
             */
            public Builder fileName(String fileName) {
                this.fileName = fileName;
                return this;
            }

            /**
             * <p>The number of addresses with the validation result &quot;Invalid&quot;.</p>
             * 
             * <strong>example:</strong>
             * <p>4</p>
             */
            public Builder invalidNum(String invalidNum) {
                this.invalidNum = invalidNum;
                return this;
            }

            /**
             * <p>Indicates whether the result can be downloaded.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isDownloadable(Boolean isDownloadable) {
                this.isDownloadable = isDownloadable;
                return this;
            }

            /**
             * <p>The task execution progress.</p>
             * 
             * <strong>example:</strong>
             * <p>100%</p>
             */
            public Builder percentage(String percentage) {
                this.percentage = percentage;
                return this;
            }

            /**
             * <p>The number of addresses that have been validated.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder processedNum(String processedNum) {
                this.processedNum = processedNum;
                return this;
            }

            /**
             * <p>The status of the task.</p>
             * 
             * <strong>example:</strong>
             * <p>completed</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The number of addresses to validate in the task.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder totalNum(String totalNum) {
                this.totalNum = totalNum;
                return this;
            }

            /**
             * <p>The number of addresses with the validation result &quot;Unknown&quot;.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder unknownNum(String unknownNum) {
                this.unknownNum = unknownNum;
                return this;
            }

            /**
             * <p>The time when the file was submitted.</p>
             * 
             * <strong>example:</strong>
             * <p>2000-01-01T00:00:00Z</p>
             */
            public Builder uploadTime(String uploadTime) {
                this.uploadTime = uploadTime;
                return this;
            }

            /**
             * <p>The number of addresses with the validation result &quot;Valid&quot;.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder validNum(String validNum) {
                this.validNum = validNum;
                return this;
            }

            public Files build() {
                return new Files(this);
            } 

        } 

    }
}
